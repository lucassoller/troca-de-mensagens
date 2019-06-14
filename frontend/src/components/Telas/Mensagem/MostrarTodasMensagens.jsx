import React from 'react'
import Modal from '../../generic/Modal/Modal'
import { Redirect} from 'react-router-dom'
import Alert from '../../generic/Alert/Alert'
import Selected from '../../../SelectedContents'
import MensagemService from '../../../Services/MensagemService'
import './MostrarTodasMensagens.css'
import LoginService  from '../../../Services/LoginService'
import MensagemCard from './MensagemCard'
export default class MostrarTodasMensagens extends React.Component {

    constructor() {
        super()
        this.state = {
            selectedReserva: {},
            selectedReservaToDelete: {},
            suite: {},
            reservas: [],
            error:'',
            selectedContent: Selected.MINHASRESERVAS,
            mensagens: [],
            ultimaPagina: false,
            paginaAtual:0,
            username: null
        }

        this.onClickLinkHome = this.onClickLinkHome.bind(this)
        this.onClickMostrarUsuario = this.onClickMostrarUsuario.bind(this)
    }

    setSelectedContent(content) {
        this.setState({
            selectedContent: content
        })
    }

    componentDidMount() {
        this.loadMensagens()
    }

    loadMensagens(){
        MensagemService.buscarTodasMensagensDoUsuario(this.state.paginaAtual)
        .then(resp =>{
            this.setState({
                mensagens: resp.data.content,
                ultimaPagina: resp.data.last
            })
        })
        .catch(err =>{
            console.log(err.data)
        })
    }


    onClickLinkHome(){
        this.setSelectedContent(Selected.HOME)
    }

    renderError() {
        return this.state.error ? <Alert text={this.state.error} alertType="danger" /> : undefined
    }

    renderTipoUsuario(mensagem){
        if(mensagem.destinatario.username == LoginService.getUserName()){
            return mensagem.remetente
        }else{
            return mensagem.destinatario
        }
    }

    onClickMostrarUsuario(username){
        this.setState({
            username: username,
            selectedContent: Selected.MOSTRARUSUARIO
        })
    }


    renderMensagens(){
        const mensagens = this.state.mensagens.map((mensagem) => {
            return <div key={mensagem.id}>
                <MensagemCard
                    usuario={this.renderTipoUsuario(mensagem).username}
                    nome={this.renderTipoUsuario(mensagem).nome}
                    destinatario={mensagem.destinatario.username}
                    fotoDestinatario={mensagem.destinatario.foto}
                    remetente={mensagem.remetente.username}
                    fotoRemetente={mensagem.remetente.foto}
                    conteudo={mensagem.conteudo}
                    dataDeEnvio={mensagem.dataDeEnvio}
                    onClickMostrarUsuario={() => this.onClickMostrarUsuario(this.renderTipoUsuario(mensagem).username)}
                />
            </div>
        })
        return <div className="mensagens">
            {mensagens}
        </div>
    }

    render() {
        if(this.state.selectedContent === Selected.MOSTRARUSUARIO)
        {
            return <Redirect to ={'/mensagem/usuario/' + `${this.state.username}`} />
        }
        return <div className="oi">
            {this.renderMensagens()}

        </div>
    }
}
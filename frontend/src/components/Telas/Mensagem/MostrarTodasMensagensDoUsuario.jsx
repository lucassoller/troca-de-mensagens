import React from 'react'
import Modal from '../../generic/Modal/Modal'
import { Redirect} from 'react-router-dom'
import Alert from '../../generic/Alert/Alert'
import Selected from '../../../SelectedContents'
import MensagemService from '../../../Services/MensagemService'
import './MostrarTodasMensagens.css'
import LoginService  from '../../../Services/LoginService'
import MensagemCard from './MensagemCard'
import '../../Home/Home.css'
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
    }

    setSelectedContent(content) {
        this.setState({
            selectedContent: content
        })
    }

    componentDidMount() {
        this.loadMensagensDoUsuario()
    }


    loadMensagensDoUsuario(){
        MensagemService.buscarRecebidasEEnviadas(this.props.match.params.username, this.state.paginaAtual)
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
                />
            </div>
        })
        return <div className="mensagens">
            {mensagens}
        </div>
    }

    render() {
        return(
        <div className="Home">
                <div className="navBar">
                    <h3><span className="Home--link" onClick={this.onClickLinkMinhasReservas}>Caixa de Entrada</span></h3>
                    <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Enviadas</span></h3>
                    <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Recebidas</span></h3>
                    <h3><span className="Home--link" onClick={this.onClickLinkLogout}>Logout</span></h3>
                </div>
                <div className="Home--content">
                    {this.renderMensagens()}
                </div>
            </div>)
    }
}
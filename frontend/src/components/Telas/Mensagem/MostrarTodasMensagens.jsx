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
            primeiraPagina: false,
            paginaAtual:-1,
            username: null,
            numeroMensagens: 0,
            numeroAtual: 0
        }

        this.onClickLinkHome = this.onClickLinkHome.bind(this)
        this.onClickMostrarUsuario = this.onClickMostrarUsuario.bind(this)
        this.onClickAnterior = this.onClickAnterior.bind(this)
        this.onClickProximo = this.onClickProximo.bind(this)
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
        MensagemService.buscarTodasMensagensDoUsuario(this.state.paginaAtual+1)
        .then(resp =>{
            this.setState({
                mensagens: resp.data.content,
                ultimaPagina: resp.data.last,
                primeiraPagina: resp.data.first,
                numeroMensagens: resp.data.totalElements,
                numeroAtual: this.state.numeroAtual + resp.data.numberOfElements,
                paginaAtual: this.state.paginaAtual + 1
            })
        })
        .catch(err =>{
            console.log(err.data)
        })
    }

    loadMensagensAnteriores(){
        MensagemService.buscarTodasMensagensDoUsuario(this.state.paginaAtual-1)
        .then(resp =>{
            if(this.state.ultimaPagina){
                this.setState({
                    numeroAtual : this.state.numeroAtual - (resp.data.totalElements % 10)
                })
            }else{
                this.setState({
                    numeroAtual: this.state.numeroAtual - resp.data.numberOfElements,
                })
            }
            this.setState({
                mensagens: resp.data.content,
                ultimaPagina: resp.data.last,
                primeiraPagina: resp.data.first,
                numeroMensagens: resp.data.totalElements,
                paginaAtual : this.state.paginaAtual - 1,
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

    onClickAnterior(){
        this.loadMensagensAnteriores()
    }

    onClickProximo(){     
        this.loadMensagens()
    }

    renderBotaoAnterior(){
        if(this.state.primeiraPagina){
            return <span className="anterior desativado">></span>        
        }else{
            return <span className="anterior ativado" onClick={this.onClickAnterior}>></span>        
        }
    }

    renderBotaoProximo(){
        if(this.state.ultimaPagina){
            return <span className="proximo desativado">></span>
        }else{
            return <span className="proximo ativado" onClick={this.onClickProximo}>></span>        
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
        return <div className="Home">
        <div className="navBar">
            <h3><span className="Home--link" onClick={this.onClickLinkMinhasReservas}>Caixa de Entrada</span></h3>
            <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Enviadas</span></h3>
            <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Recebidas</span></h3>
            <h3><span className="Home--link" onClick={this.onClickLinkLogout}>Logout</span></h3>
        </div>
        <div className="Home--content">
            <div className="Home--header">
                <div className="Home--username">
                    {LoginService.getUserName()}                   
                </div>
                <div className="barra">|</div>
                <div className="sair">
                    Sair
                </div>
            </div>
            <div className="page">
                <div className="pagina">
                    {this.state.numeroAtual-9} - {this.state.numeroAtual} de {this.state.numeroMensagens} mensagens
                <div className="botoes">
                    {this.renderBotaoAnterior()}
                    {this.renderBotaoProximo()}
                </div>  
            </div>               
            </div>
                {this.renderMensagens()}
            
        </div>
    </div>
        
    }
}
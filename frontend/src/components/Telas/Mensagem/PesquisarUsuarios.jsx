import React from 'react'
import { Redirect} from 'react-router-dom'
import Alert from '../../generic/Alert/Alert'
import Selected from '../../../SelectedContents'
import UsuarioService from '../../../Services/UsuarioService'
import './MostrarTodasMensagens.css'
import LoginService  from '../../../Services/LoginService'
export default class MostrarTodasMensagens extends React.Component {

    constructor() {
        super()
        this.state = {
            error:'',
            usuarios: [],
            ultimaPagina: false,
            primeiraPagina: false,
            paginaAtual:-1,
            username: null,
            numeroUsuarios: 0,
            numeroAtual: 0,
            modal: '',
            errorModal: '',
            success: false,
            usuarioParaPesquisar: '',
            mensagemParaPesquisar: ''
        },this.getInitialState()
        this.handdleChange = this.handdleChange.bind(this)
        this.onClickLinkHome = this.onClickLinkHome.bind(this)
        this.onClickLinkLogout = this.onClickLinkLogout.bind(this)
        this.onClickMostrarUsuario = this.onClickMostrarUsuario.bind(this)
        this.onClickAnterior = this.onClickAnterior.bind(this)
        this.onClickProximo = this.onClickProximo.bind(this)
        this.onClickPesquisarUsuarios = this.onClickPesquisarUsuarios.bind(this)
        this.onClickPesquisarMensagens = this.onClickPesquisarMensagens.bind(this)
    }

    setSelectedContent(content) {
        this.setState({
            selectedContent: content
        })
    }

    componentDidMount() {
        this.loadUsuarios()
    }

    renderInicial(){
        if(this.state.numeroAtual < 10){
            return this.state.numeroAtual;
        }else{
            return this.state.numeroAtual - 9
        }
    }

    loadUsuarios(){
        UsuarioService.buscarUsuariosPorUsername(this.props.match.params.username, this.state.paginaAtual+1)
        .then(resp =>{
            this.setState({
                usuarios: resp.data.content,
                ultimaPagina: resp.data.last,
                primeiraPagina: resp.data.first,
                numeroUsuarios: resp.data.totalElements,
                numeroAtual: this.state.numeroAtual + resp.data.numberOfElements,
                paginaAtual: this.state.paginaAtual + 1
            })
        })        
    }

    onClickLinkLogout(){
        LoginService.logout()
        this.setSelectedContent(Selected.LOGIN)
    }

    onCloseModal(){
        this.setState({
            modal: ''
        })
        this.getInitialState()
    }

    loadUsuariosAnteriores(){
        UsuarioService.buscarUsuariosPorUsername(this.props.match.params.username, this.state.paginaAtual-1)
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
                usuarios: resp.data.content,
                ultimaPagina: resp.data.last,
                primeiraPagina: resp.data.first,
                numeroUsuarios: resp.data.totalElements,
                paginaAtual : this.state.paginaAtual - 1,
            })
        })
        .catch(err =>{
            console.log(err.data)
        })
    }

    onClickLinkEscrever(){
        this.setState({
            modal: "true"
        })
    }


    onClickLinkHome(){
        this.setSelectedContent(Selected.HOME)
    }

    onClickPesquisarUsuarios(){
        this.setState({
            selectedContent: Selected.PESQUISARUSUARIOS
        })
    }

    onClickPesquisarMensagens(){
        this.setState({
            selectedContent: Selected.PESQUISARMENSAGENS
        })
    }

    renderErrorModal(){
        return this.state.errorModal ? <Alert text={this.state.errorModal} alertType="danger" /> : undefined
    }

    renderError() {
        return this.state.error ? <Alert text={this.state.error} alertType="danger" /> : undefined
    }

    onClickMostrarUsuario(username){
        this.setState({
            username: username,
            selectedContent: Selected.MOSTRARUSUARIO
        })
    }

    onClickAnterior(){
        this.loadUsuariosAnteriores()
    }

    onClickProximo(){     
        this.loadUsuarios()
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

    renderUsuarios(){
        const usuarios = this.state.usuarios.map((usuario) => {
            return <div key={usuario.username}>
                <UsuarioCard
                    usuario={usuario.username}
                    nome={usuario.nome}
                    onClickMostrarUsuario={() => this.onClickMostrarUsuario(usuario.username)}
                />
            </div>
        })
        return <div className="mensagens">
            {usuarios}
        </div>
    }

    render() {
        if(this.state.selectedContent === Selected.MOSTRARUSUARIO)
        {
            return <Redirect to ={'/mensagem/usuario/' + `${this.state.username}`} />
        }
        if( this.state.selectedContent === Selected.LOGIN){
            return <Redirect to='/' />
        }
        return <div className="Home">
        <div className="navBar">
            <div className="navbar--buttons">
                <span className="Home--button" onClick={this.onClickLinkEscrever}><h5>Escrever mensagem</h5></span>
                <h3><span className="Home--link" onClick={this.onClickLinkMinhasReservas}>Caixa de Entrada</span></h3>
                <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Enviadas</span></h3>
                <h3><span className="Home--link" onClick={this.onClickLinkReservarSuites}>Editar Perfil</span></h3>
                {this.renderSuccess()}
            </div>
        </div>
        <div className="Home--content">
            <div className="Home--header">
                <div className="inputs">
                    <div class="input-group col-md-5">
                        <input onChange={this.handdleChange} type="text" class="form-control" placeholder="Pesquisar mensagens" aria-label="Recipient's username" aria-describedby="button-addon2" name="mensagemParaPesquisar" value={this.state.mensagemParaPesquisar}/>
                        <div class="input-group-append">
                            <button class="btn btn-outline-secondary" type="button" id="button-addon2" onClick={this.onClickPesquisarMensagens}>Pesquisar</button>
                        </div>
                    </div>
                    <div class="input-group col-md-5">
                        <input onChange={this.handdleChange} type="text" class="form-control" placeholder="Pesquisar usuários" aria-label="Recipient's username" aria-describedby="button-addon2" name="usuarioParaPesquisar" value={this.state.usuarioParaPesquisar}/>
                        <div class="input-group-append">
                            <button class="btn btn-outline-secondary" type="button" id="button-addon2" onClick={this.onClickPesquisarUsuarios}>Pesquisar</button>
                        </div>
                    </div>
            </div>
                <div className="Home--username">
                    <div className="user">
                    {LoginService.getUserName()}   
                    </div>                                   
                </div>
                <div className="barra">|</div>
                <span className="sair" onClick={this.onClickLinkLogout}>
                    Sair
                </span>
            </div>
            <div className="page">
                <div className="pagina">
                    {this.renderInicial()} - {this.state.numeroAtual} de {this.state.numeroUsuarios} usuários
                <div className="botoes">
                    {this.renderBotaoAnterior()}
                    {this.renderBotaoProximo()}
                </div>  
            </div>               
            </div>
                {this.renderUsuarios()}    
                {this.renderModal()} 

        </div>
    </div>    
    }
}
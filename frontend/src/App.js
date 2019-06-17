import React, { Component } from 'react';
import LoginForm from './components/LoginForm/LoginForm'
import NotFound from './components/NotFound/NotFound'
import { Switch, Route, Redirect} from 'react-router-dom'
import './App.css';
import MostrarTodasMensagensDoUsuario from './components/Telas/Mensagem/MostrarTodasMensagensDoUsuario';
import MostrarTodasMensagens from './components/Telas/Mensagem/MostrarTodasMensagens';
import PesquisarMensagens from './components/Telas/Mensagem/PesquisarMensagens'
import PesquisarUsuarios from './components/Telas/Usuario/PesquisarUsuarios'

class App extends Component {
  render() {
    return (
      <div>
        <Switch>
            <Route path="/404" component={NotFound} />
            <Route path="/" exact component={LoginForm} />
            <Route path="/home" component={MostrarTodasMensagens} />    
            <Route path="/mensagem/usuario/:username" component={MostrarTodasMensagensDoUsuario} />
            <Route path="/mensagem/todas/:conteudo" component={PesquisarMensagens} />
            <Route path="/buscar/usuarios/:username" component={PesquisarUsuarios} />
            <Redirect to="/404"/>
          </Switch>
      </div>
    );
  }
}

export default App;

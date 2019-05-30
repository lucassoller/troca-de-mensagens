package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.security.Timestamp;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.service.usuario.BuscarUsuarioPorUsernameService;

@Service
public class ExcluirMensagemService {
    @Autowired
    IMensagemRepository mensagemRepository;

    @Autowired
    BuscarMensagemPorIdService buscarMensagem;

    @Autowired
    BuscarUsuarioPorUsernameService buscarUsuario;

    public void remover(Integer id, String username){
        if(Objects.isNull(id) || id <= 0){
            throw new IllegalArgumentException("O Id não pode ficar em branco");
        }

        if(Objects.isNull(username) || username.isEmpty()){
            throw new IllegalArgumentException("O nome de usuário não pode ficar em branco");
        }

        Mensagem mensagem = buscarMensagem.buscar(id);
        buscarUsuario.buscar(username);

        // if(!mensagem.isMostrarParaDestinatario() && !mensagem.isMostrarParaRemetente()){
        //     mensagemRepository.delete(mensagem);
        // }else{
        //     if(mensagem.getDestinatario().getUsername().equals(username)){
        //         mensagem.setMostrarParaDestinatario(false);
        //     }else{
        //         mensagem.setMostrarParaRemetente(false);
        //     }
        //     mensagemRepository.save(mensagem);
        // }
        mensagemRepository.delete(mensagem);
    }
}
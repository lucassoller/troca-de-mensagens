package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.service.usuario.BuscarUsuarioPorUsernameService;

@Service
public class BuscarMensagemPorUsuarioService {
	@Autowired
	IMensagemRepository mensagemRepository;

	@Autowired
	BuscarUsuarioPorUsernameService buscarUsuario;

	public List<Mensagem> buscar(String username) {
		if (Objects.isNull(username) || username.isEmpty()) {
			throw new IllegalArgumentException("Usuário não cadastrado");
		}

		Usuario usuario = buscarUsuario.buscar(username);
        List<Mensagem> mensagens = mensagemRepository.findByRemetenteOrDestinatario(usuario);
        if(mensagens.size() == 0){
            throw new IllegalArgumentException("Nenhum mensagem foi encontrada");
        }else{
            return mensagens;
        }

		
	}
}

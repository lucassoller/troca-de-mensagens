package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;

@Service
public class BuscarMensagemPorUsuario {
	@Autowired
	IMensagemRepository mensagemRepository;

	public List<Mensagem> buscar(Usuario usuario) {
		if (Objects.isNull(usuario)) {
			throw new IllegalArgumentException("Usuário não cadastrado");
		}
        List<Mensagem> mensagens = mensagemRepository.findByRemetenteOrDestinatarioLike(usuario);
        if(mensagens.size() == 0){
            throw new IllegalArgumentException("Nenhum mensagem foi encontrada");
        }else{
            return mensagens;
        }

		
	}
}

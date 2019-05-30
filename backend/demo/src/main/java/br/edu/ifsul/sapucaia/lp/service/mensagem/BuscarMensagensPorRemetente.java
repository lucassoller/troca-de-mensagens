package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;

@Service
public class BuscarMensagensPorRemetente {
	@Autowired
	IMensagemRepository mensagemRepository;

	public List<Mensagem> buscar(Usuario remetente) {
		if (Objects.isNull(remetente)) {
			throw new IllegalArgumentException("Usuário não cadastrado");
		}
        List<Mensagem> mensagens = mensagemRepository.findByRemetente(remetente);
        if(mensagens.size() == 0){
            throw new IllegalArgumentException("Nenhum mensagem foi encontrada");
        }else{
            return mensagens;
        }

		
	}
}
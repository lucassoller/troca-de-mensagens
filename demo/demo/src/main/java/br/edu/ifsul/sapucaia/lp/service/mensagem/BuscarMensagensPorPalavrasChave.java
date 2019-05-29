package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.security.password.Criptografia;

@Service
public class BuscarMensagensPorPalavrasChave {
	@Autowired
	IMensagemRepository mensagemRepository;

	public List<Mensagem> buscar(String conteudo) {
		if (Objects.isNull(conteudo)) {
			throw new IllegalArgumentException("Nenhuma mensagem encontrada");
		}
        List<Mensagem> mensagens = mensagemRepository.findByConteudoContaing(conteudo);
        if(mensagens.size() == 0){
            throw new IllegalArgumentException("Não encontrado");
        }else{
            return mensagens;
        }
	}
}

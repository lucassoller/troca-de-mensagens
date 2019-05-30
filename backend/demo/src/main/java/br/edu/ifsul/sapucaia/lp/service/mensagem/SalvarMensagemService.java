package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.security.Timestamp;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.security.UserPrincipal;

@Service
public class SalvarMensagemService {
    @Autowired
    IMensagemRepository mensagemRepository;

    public void salvar(Mensagem mensagem){

        if(Objects.isNull(mensagem.getConteudo()) || mensagem.getConteudo().isEmpty()){
            throw new IllegalArgumentException("O conteúdo da mensagem não pode ficar em branco");
        }
        
        mensagemRepository.save(mensagem);
    }

}
package br.edu.ifsul.sapucaia.lp.service.mensagem;

import java.security.Timestamp;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;

@Service
public class ExcluirMensagemService {
    @Autowired
    IMensagemRepository mensagemRepository;

    @Autowired
    BuscarMensagensPorPalavrasChave buscarMensagemPorPalavrasChave;

    public void remover(String conteudo){
        if(Objects.isNull(conteudo)){
            throw new IllegalArgumentException("A mensagem não pode estar em branco");
        }

        Mensagem mensagemParaExcluir = (Mensagem) buscarMensagemPorPalavrasChave.buscar(conteudo);
        mensagemRepository.delete(mensagemParaExcluir);

    }

}
package br.edu.ifsul.sapucaia.lp.repository;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    Optional<Mensagem> findById(Long id);

    // Listar todas mensagens do usuario ordenar pro horaa
    List<Mensagem> findByRemetenteOrDestinatarioLike(Usuario usuario);

    // Filtrar pelo nome dos remetentes e ordenar
    List<Mensagem> findByRemetente(Usuario remetente);

    // Filtrar pelo conteudo e ordenar
    List<Mensagem> findByConteudoContaing(String conteudo);

	
}


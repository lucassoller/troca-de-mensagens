package br.edu.ifsul.sapucaia.lp.repository;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    Optional<Mensagem> findById(Long id);
    List<Mensagem> findByRemetenteOrDestinatario(Usuario usuario);
    List<Mensagem> findByRemetente(Usuario remetente);
    List<Mensagem> findByConteudoContaining(String conteudo);
}
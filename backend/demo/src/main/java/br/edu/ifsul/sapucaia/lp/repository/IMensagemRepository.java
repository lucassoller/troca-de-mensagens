package br.edu.ifsul.sapucaia.lp.repository;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    Optional<Mensagem> findById(Long id);
    List<Mensagem> findByRemetenteOrDestinatario(Usuario remetente, Usuario destinatario);
    List<Mensagem> findByRemetenteOrderByDataDeEnvioDesc(Usuario remetente);
    List<Mensagem> findByConteudoContainingOrderByDataDeEnvioDesc(String conteudo);

    @Query("select a from Mensagem a where a.remetente.username like :username and a.mostrarParaRemetente = true or a.destinatario.username like :username and a.mostrarParaDestinatario = true order by a.dataDeEnvio desc")
    List<Mensagem> queryByMensagens(@Param("username")String username);
}
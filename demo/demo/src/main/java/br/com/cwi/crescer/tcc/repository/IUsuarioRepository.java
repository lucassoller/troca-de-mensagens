package br.com.cwi.crescer.tcc.repository;

import br.com.cwi.crescer.tcc.dominio.Usuario;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepository extends JpaRepository<Usuario, String> {
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByUsernameAndSenha(String username, String senha);
    List<Usuario> findAllByUsernameLike(String username);
}

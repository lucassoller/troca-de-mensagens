package br.edu.ifsul.sapucaia.lp.repository;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    List<Mensagem> findById(Long id);
    String findByRemetente (Usuario remetente);
	Mensagem findOne(Integer id);
}

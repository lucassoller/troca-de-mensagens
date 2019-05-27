package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Response.MensagemResponse;

public interface MensagemRepository extends JpaRepository<Mensagem, Integer> {
	static List<Mensagem> findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	MensagemResponse queryById(Long id);

	@Query("select p from Post p where p.usuario.id = :id order by p.dataPostagem desc")
	List<MensagemResponse> queryByUsuario(@Param("id") Long id);

	@Query("select p from Post p where p.privacidadePost like 'PUBLICO' and p.usuario.id = :id order by p.dataPostagem desc")
	List<MensagemResponse> findByUsuario(@Param("id") Long id);

	@Query("select p from Post p inner join Usuario u on p.usuario.id = u.id inner join Amizade a on a.usuarioDestinatario.id = u.id where a.statusAmizade like 'AMIGOS' and p.privacidadePost like 'PUBLICO' and a.usuarioRemetente.id = :id order by p.dataPostagem desc")
	List<MensagemResponse> findAll(@Param("id") Long id);

	// Optional<Mensagem> save(Mensagem Mensagem);
}
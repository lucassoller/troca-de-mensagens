package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Response.UsuarioResponse;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

	List<Usuario> findAll();

	List<Usuario> findById(Long id);

	Optional<UsuarioResponse> queryById(Long id);

	Optional<Usuario> findByEmail(String email);

	@Query("select u from Usuario u where u.nomeCompleto like :nomeCompletoOuEmail% or u.email like :nomeCompletoOuEmail%")
	List<UsuarioResponse> findByNomeCompletoOrEmail(@Param("nomeCompletoOuEmail") String nomeCompletoOuEmail);

	Optional<Usuario> findByEmailAndSenha(String email, String senha);

	void delete(Usuario usuario);
}

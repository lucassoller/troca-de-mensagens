package com.example.demo;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class UsuarioPrincipal {

	private static final String DEFAULT_ROLE = "ROLE_USER";

	private Long id;

	private String nome;

	private String apelido;

	private String email;

	@JsonIgnore
	private String senha;

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getApelido() {
		return this.apelido;
	}

	public void setApelido(String apelido) {
		this.apelido = apelido;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return this.senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public UsuarioPrincipal(Long id, String nome, String apelido, String email, String senha) {
		this.id = id;
		this.nome = nome;
		this.apelido = apelido;
		this.email = email;
		this.senha = senha;
	}

	public String getUsername() {
		return email;
	}

	public String getPassword() {
		return senha;
	}

	public boolean isAccountNonExpired() {
		return true;
	}

	public boolean isAccountNonLocked() {
		return true;
	}

	public boolean isCredentialsNonExpired() {
		return true;
	}

	public boolean isEnabled() {
		return true;
	}
}
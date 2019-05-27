package com.example.demo;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.springframework.web.bind.annotation.RequestMapping;

@Entity
@Table(name="Usuario")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="USUARIO", nullable=false, length=100 ,unique=true)
	private String usuario;
	
	@Column(name="NOME", nullable=false, length=100)
	private String nome;
	
	@Column(name="EMAIL", nullable=false, length=20, unique=true)
	private String email;
	
	@Column(name="SENHA", nullable=false, length=30)
	private String senha;
	
	@Column(name="IMAGEM", length=300)
	private String url;
	
	@OneToMany(mappedBy="usuario")
	private List<Mensagem>mensagem;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public List<Mensagem> getMensagem() {
		return mensagem;
	}
	public void setMensagens(List<Mensagem> mensagem) {
		this.mensagem = mensagem;
	}
	public Usuario(String nome, String usuario, String email, String senha, String url, List<Mensagem> mensagem) {
		super();
		this.nome = nome;
		this.usuario = usuario;
		this.email = email;
		this.senha = senha;
		this.url = url;
		this.mensagem = mensagem;
	}
	public Usuario() {
		super();
	}
}

package com.example.demo;

import java.net.URL;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "MENSAGEM")
public class Mensagem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_USUARIO", nullable = false, precision = 10, unique = true)
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "ID_USUARIO")
	private Usuario remetente;
	private Usuario destinatario;

	@Column(name = "DATA_ENVIO", nullable = false, length = 12)
	private Timestamp dataDeEnvio;

	@Column(name = "CONTEUDO", nullable = false, length = 1000)
	private String conteudo;

	private String imagem;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Usuario getRemetente() {
		return remetente;
	}

	public void setRemetente(Usuario remetente) {
		this.remetente = remetente;
	}

	public Usuario getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(Usuario destinatario) {
		this.destinatario = destinatario;
	}

	public Timestamp getDataDeEnvio() {
		return dataDeEnvio;
	}

	public void setDataDeEnvio(Timestamp dataDeEnvio) {
		this.dataDeEnvio = dataDeEnvio;
	}

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

	public String getImagem() {
		return imagem;
	}

	public void setImagem(String imagem) {
		this.imagem = imagem;
	}

	public Mensagem(Integer id, Usuario remetente, Usuario destinatario, Timestamp dataDeEnvio, String conteudo,
			String imagem) {
		super();
		this.id = id;
		this.remetente = remetente;
		this.destinatario = destinatario;
		this.dataDeEnvio = dataDeEnvio;
		this.conteudo = conteudo;
		this.imagem = imagem;
	}

	public Mensagem() {
		super();
	}
}

package br.edu.ifsul.sapucaia.lp.dominio.dto;

import java.security.Timestamp;

import br.edu.ifsul.sapucaia.lp.dominio.Usuario;

public class MensagemDto {

	private Usuario remetente;
	private Timestamp dataDeEnvio;
	private String conteudo;
	private Usuario destinatario;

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
}

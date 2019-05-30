package br.edu.ifsul.sapucaia.lp.dominio.dto;

public class MensagemRequestDto {
	private String remetente;
	private String conteudo;
	private String destinatario;

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

	public String getRemetente() {
		return remetente;
	}

	public void setRemetente(String remetente) {
		this.remetente = remetente;
	}

	public String getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(String destinatario) {
		this.destinatario = destinatario;
	}


	public MensagemRequestDto() {
	}

	public MensagemRequestDto(String remetente, String destinatario, String conteudo) {
		this.remetente = remetente;
		this.destinatario = destinatario;
		this.conteudo = conteudo;
	}

}

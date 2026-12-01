package br.edu.ifsul.sapucaia.lp.dominio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Mensagem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "usuario_remetente")
    private Usuario remetente;
    
    @ManyToOne
	@JoinColumn(name = "usuario_destinatario")
	private Usuario destinatario;

	private Date dataDeEnvio;

	private String conteudo;

	public Mensagem(Usuario remetente, Usuario destinatario, String conteudo) {
		this.remetente = remetente;
		this.destinatario = destinatario;
		this.conteudo = conteudo;
		this.dataDeEnvio = new Date();
	}
}

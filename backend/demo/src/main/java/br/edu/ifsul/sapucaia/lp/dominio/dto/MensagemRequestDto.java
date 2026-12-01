package br.edu.ifsul.sapucaia.lp.dominio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MensagemRequestDto {

	private String conteudo;

	private String destinatario;
}

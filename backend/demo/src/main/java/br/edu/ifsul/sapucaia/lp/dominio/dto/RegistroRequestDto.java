
package br.edu.ifsul.sapucaia.lp.dominio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroRequestDto {

    private String username;

    private String nome;

    private String senha;

    private String confirmarSenha;
}

package br.edu.ifsul.sapucaia.lp.dominio.dto;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String username;

    private String senha;
}

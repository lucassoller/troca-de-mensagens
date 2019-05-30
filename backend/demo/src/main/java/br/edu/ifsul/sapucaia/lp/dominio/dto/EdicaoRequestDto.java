package br.edu.ifsul.sapucaia.lp.dominio.dto;

public class EdicaoRequestDto {
    private String username;
    private String foto;
    private String senha;
    private String confirmarSenha;

    public EdicaoRequestDto() {

    }

    public EdicaoRequestDto(String username, String foto, String senha, String confirmarSenha) {
        this.username = username;
        this.foto = foto;
        this.senha = senha;
        this.confirmarSenha = confirmarSenha;
    }

    public String getSenha() {
        return this.senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getConfirmarSenha() {
        return this.confirmarSenha;
    }

    public void setConfirmarSenha(String confirmarSenha) {
        this.confirmarSenha = confirmarSenha;
    }

    public String getFoto() {
        return this.foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}

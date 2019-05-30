
package br.edu.ifsul.sapucaia.lp.dominio.dto;
public class RegistroRequestDto {

    private String username;
    private String senha;
    private String confirmarSenha;
    private String foto;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public RegistroRequestDto() {
    }

    public RegistroRequestDto (String username, String senha, String confirmarSenha, String foto){
        this.username = username;
        this.senha = senha;
        this.confirmarSenha = confirmarSenha;
        this.foto = foto;
    }

    public String getConfirmarSenha() {
        return confirmarSenha;
    }

    public void setConfirmarSenha(String confirmarSenha) {
        this.confirmarSenha = confirmarSenha;
    }
}

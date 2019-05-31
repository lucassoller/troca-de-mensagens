package br.edu.ifsul.sapucaia.lp.dominio;
import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.persistence.*;
import java.util.Optional;

@Entity
public class Usuario {

    @Id
    @Column(unique = true)
    private String username;

    @JsonIgnore
    @Column(nullable = false)
    private String senha;
    private String foto;

    @JsonIgnore
    public Optional<String> getRole() {
        return Optional.of("Usuario normal");
    }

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

    public Usuario() {
    }

    public Usuario (String username, String senha, String foto){
        this.username = username;
        this.senha = senha;
        this.foto = foto;
    }
}

package br.edu.ifsul.sapucaia.lp.dominio;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Optional;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @Column(unique = true)
    private String username;

    private String nome;

    @JsonIgnore
    @Column(nullable = false)
    private String senha;

    @JsonIgnore
    public Optional<String> getRole() {
        return Optional.of("Usuario normal");
    }
}

package br.edu.ifsul.sapucaia.lp.web;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IUsuarioRepository;
import br.edu.ifsul.sapucaia.lp.security.UserPrincipal;
import br.edu.ifsul.sapucaia.lp.service.usuario.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RequestMapping("/usuario")
@RestController
public class UsuarioController {

    @Autowired
    private BuscarPorUsernameESenha buscarPorUsernameESenha;

    @Autowired
    private BuscarUsernameUsado buscarUsernameUsado;

    @Autowired
    private BuscarUsuariosPorNomeDeUsuario buscarUsuariosPorNomeDeUsuario;

    @Autowired
    private EditarUsuario editarUsuario;

    @GetMapping
    public List<Usuario> listar(){
        return repository.findAll();
    }

    @GetMapping("/buscar/{username}/{senha}")
    public Usuario buscarPorUsernameESenha(@PathVariable("username") String username, @PathVariable("senha") String senha){
        return buscarPorUsernameESenha.buscar(username,senha);
    }

    @GetMapping("/buscar/{username})
    public Usuario buscarUsuariosPorNomeDeUsuario(@PathVariable("username") String username){
        return buscarUsuariosPorNomeDeUsuario.buscar(username);
    }

    @PutMapping
    public void editar(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestBody EdicaoDto edicaoDto){
        editarUsuario.editar(userPrincipal, edicaoDto);
    }

}


}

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

@RequestMapping("/public/usuario")
@RestController
public class UsuarioController {

    @Autowired
    private BuscarUsernameUsadoService buscarUsernameUsado;

    @Autowired
    private BuscarUsuariosPorNomeDeUsuarioService buscarUsuariosPorNomeDeUsuario;

    @Autowired
    private EditarUsuario editarUsuario;

    @Autowired
    private IUsuarioRepository usuarioRepository; 

    @Autowired
    private RemoverUsuarioService removerUsuarioService;

    @GetMapping
    public List<Usuario> listar(){
        return repository.findAll();
    }

    @GetMapping("/buscar/{username})
    public Usuario buscarUsuariosPorNomeDeUsuario(@PathVariable("username") String username){
        return buscarUsuariosPorNomeDeUsuario.buscar(username);
    }

    @PutMapping
    public void editar(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestBody EdicaoDto edicaoDto){
        editarUsuario.editar(userPrincipal, edicaoDto);
    }

    @DeleteMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable("username") String username){
        removerUsuarioService.remover(username);
    }
}    





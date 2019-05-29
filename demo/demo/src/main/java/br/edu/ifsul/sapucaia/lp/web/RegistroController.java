 package br.edu.ifsul.sapucaia.lp.web;

 import br.edu.ifsul.sapucaia.lp.dominio.dto.UsuarioDto;
 import br.edu.ifsul.sapucaia.lp.service.usuario.SalvarUsuarioService;
 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.http.HttpStatus;
 import org.springframework.web.bind.annotation.*;

@RequestMapping("/public/registro")
@RestController
public class RegistroController {

    @Autowired
    private SalvarUsuarioService salvarUsuarioService;

    @Autowired
    private EditarUsuario editarUsuario;

   @GetMapping
    public List<Usuario> listar(){
        return repository.findAll();
    }

@RequestMapping("/editar/{username}")
@ResponseStatus(HttpStatus.OK)
@PutMapping
    public void editar( @PathVariable(value = "username") String username, @RequestBody EdicaoDto edicaoDto){
        editarUsuario.editar(username, edicaoDto);
    }
     
@RequestMapping("/salvar")
  @ResponseStatus(HttpStatus.OK)
@PostMapping
public String salvar(@RequestParam(" username ") String username,
@RequestParam("senha") String senha, @RequestParam("foto") String foto){
Usuario novoUsuario = new Usuario(username, senha, foto);
salvarUsuarioService.salvar(novoUsuario);

}

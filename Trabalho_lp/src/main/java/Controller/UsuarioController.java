package Controller;

import java.nio.file.attribute.UserPrincipal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Usuario;

import Repository.UsuarioRepository;
import Service.BuscarUsuarioPorEmailService;
import Service.BuscarUsuarioPorIdService;
import Service.BuscarUsuarioPorNomeOuEmailService;
import Service.BuscarUsuarioResponsePorIdService;
import Service.SalvarUsuarioService;

@RequestMapping("/usuario")
@RestController
public class UsuarioController {

	@Autowired
	private UsuarioRepository repository;

	@Autowired
	private BuscarUsuarioPorIdService buscarUsuarioPorIdService;

	@Autowired
	private SalvarUsuarioService salvarUsuarioService;

	@Autowired
	private BuscarUsuarioPorNomeOuEmailService buscarUsuarioPorNomeOuEmailService;

	@Autowired
	UsuarioRepository usuarioRepository;

	@Autowired
	BuscarUsuarioPorEmailService buscarUsuarioPorEmailService;

	@Autowired
	BuscarUsuarioResponsePorIdService buscarUsuarioResponsePorIdService;

	@GetMapping
	public List<Usuario> listar() {
		return repository.findAll();
	}

	@GetMapping("/{id}")
	public Usuario buscarPorId(@PathVariable("id") Long id) {
		return buscarUsuarioPorIdService.buscar(id);
	}

	@GetMapping("/buscar/{nomeCompletoOuEmail}")
	public List<Usuario> buscarPorNomeOuEmail(@PathVariable("nomeCompletoOuEmail") String nomeCompletoOuEmail) {
		return null; // so p nao dar erro
	//	return buscarUsuarioPorNomeOuEmailService.buscar(nomeCompletoOuEmail);
	}
}
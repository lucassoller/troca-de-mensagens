package br.edu.ifsul.sapucaia.lp.web.mensagem;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.dto.MensagemRequestDto;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagemPorUsuarioService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorPalavrasChave;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorRemetenteService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.ExcluirMensagemService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.SalvarMensagemService;

@RequestMapping("/mensagem")
@RestController
public class MensagemController {

	@Autowired
	private BuscarMensagemPorUsuarioService buscarMensagemPorUsuario;

	@Autowired 
	private BuscarMensagensPorPalavrasChave buscarMensagensPorPalavrasChave;

	@Autowired
	private BuscarMensagensPorRemetenteService buscarMensagensPorRemetente;

	@Autowired
	private ExcluirMensagemService excluirMensagemService;

	@Autowired
	private SalvarMensagemService salvarMensagemService;

	@Autowired
	private IMensagemRepository mensagemRepository;

	@PostMapping("/salvar")
	@ResponseStatus(HttpStatus.CREATED)
	public void salvar(@RequestBody MensagemRequestDto mensagemDto) {
		salvarMensagemService.salvar(mensagemDto);
	}

	
	@GetMapping
	@ResponseBody
	public List<Mensagem> buscarTodos() {
		return mensagemRepository.findAll();
	}

	@GetMapping("/buscar/usuario/{username}")
	@ResponseBody
	public List<Mensagem> buscarPorUsuario(@PathVariable("username") String username) {
		return buscarMensagemPorUsuario.buscar(username);
	}

	@GetMapping("/buscar/palavras/{palavraschave}")
	@ResponseBody
	public List<Mensagem> buscarPorPalavrasChave(@PathVariable("palavraschave") String palavrasChave) {
		return buscarMensagensPorPalavrasChave.buscar(palavrasChave);
	}

	@GetMapping("/buscar/usuario/remetente/{remetente}")
	@ResponseBody
	public List<Mensagem> buscarPorRemetente(@PathVariable("remetente") String remetente){
		return buscarMensagensPorRemetente.buscar(remetente);
	}
	
	@DeleteMapping("/{id}/{username}")
    public void delete(@PathVariable("id") Integer id, @PathVariable("username") String username) {
		excluirMensagemService.remover(id, username);
    }
}
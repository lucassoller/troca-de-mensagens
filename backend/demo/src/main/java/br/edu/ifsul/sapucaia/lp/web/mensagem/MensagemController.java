package br.edu.ifsul.sapucaia.lp.web.mensagem;

import java.nio.file.attribute.UserPrincipal;
import java.security.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.dto.MensagemRequestDto;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagemPorUsuarioService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorPalavrasChave;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorRemetenteService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.ExcluirMensagemService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.SalvarMensagemService;

@RequestMapping("/public/mensagem")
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

	@PostMapping("/salvar")
	@ResponseStatus(HttpStatus.CREATED)
	public void salvar(@RequestBody MensagemRequestDto mensagemDto) {
		salvarMensagemService.salvar(mensagemDto);
	}

	@GetMapping("/buscar/usuario")
	@ResponseBody
	public List<Mensagem> buscarPorUsuario(@RequestParam("username") String username) {
		return buscarMensagemPorUsuario.buscar(username);
	}

	@GetMapping("/buscar/palavaras")
	@ResponseBody
	public List<Mensagem> buscarPorPalavrasChave(@RequestParam("palavraschave") String palavrasChave) {
		return buscarMensagensPorPalavrasChave.buscar(palavrasChave);
	}

	@GetMapping("/buscar/remetente")
	@ResponseBody
	public List<Mensagem> buscarPorRemetente(@RequestParam("remetente") String remetente){
		return buscarMensagensPorRemetente.buscar(remetente);
	}
	
	@DeleteMapping
    public void delete(@RequestParam("id") Integer id, @RequestParam("username") String username) {
		excluirMensagemService.remover(id, username);
    }
}
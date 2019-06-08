package br.edu.ifsul.sapucaia.lp.web.mensagem;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.dto.MensagemRequestDto;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagemPorIdService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagemPorUsuarioService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorDestinatarioService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorRemetenteService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensRecebidasEEnviadasService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensRecebidasOuEnviadasService;
import br.edu.ifsul.sapucaia.lp.service.mensagem.SalvarMensagemService;

@RequestMapping("/mensagem")
@RestController
public class MensagemController {

	@Autowired
	private BuscarMensagemPorUsuarioService buscarMensagemPorUsuario;

	// @Autowired 
	// private BuscarMensagensPorPalavrasChave buscarMensagensPorPalavrasChave;

	@Autowired
	private BuscarMensagensPorRemetenteService buscarMensagensPorRemetente;

	@Autowired
	private BuscarMensagensPorDestinatarioService buscarMensagensPorDestinatario;

	@Autowired
	private SalvarMensagemService salvarMensagemService;

	@Autowired
	private BuscarMensagemPorIdService buscarMensagemPorId;

	@Autowired
	private BuscarMensagensRecebidasEEnviadasService buscarMensagens;

	@Autowired
	private BuscarMensagensRecebidasOuEnviadasService buscarMensagensRecebidasOuEnviadas;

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

	@GetMapping("/buscar/{id}")
	@ResponseBody
	public Mensagem buscarPorId(@PathVariable("id") int id) {
		return buscarMensagemPorId.buscar(id);
	}
	// GET

	@GetMapping("/buscar/{username1}/{username2}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarRecebidasEEnviadas(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("pagina") int pagina) {
		return buscarMensagens.buscar(username1, username2, "", pagina);
	}

	@GetMapping("/buscar/recebidas/{username1}/{username2}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarMensagensRecebidas(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("pagina") int pagina) {
		return buscarMensagensRecebidasOuEnviadas.buscar(username1, username2, "", pagina);
	}

	@GetMapping("/buscar/enviadas/{username1}/{username2}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarMensagensEnviadas(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("pagina") int pagina) {
		return buscarMensagensRecebidasOuEnviadas.buscar(username2, username1, "", pagina);
	}

	@GetMapping("/buscar/usuario/{username}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorUsuario(@PathVariable("username") String username, @PathVariable("pagina") int pagina) {
		return buscarMensagemPorUsuario.buscar(username, "", pagina);
	}

	@GetMapping("/buscar/usuario/remetente/{remetente}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorRemetente(@PathVariable("remetente") String remetente, @PathVariable("pagina") int pagina){
		return buscarMensagensPorRemetente.buscar(remetente, "",pagina);
	}

	@GetMapping("/buscar/usuario/destinatario/{destinatario}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorDestinatario(@PathVariable("destinatario") String destinatario, @PathVariable("pagina") int pagina){
		return buscarMensagensPorDestinatario.buscar(destinatario, "", pagina);
	}


	// GET COM CONTEUDO
	@GetMapping("/buscar/{username1}/{username2}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarRecebidasEEnviadasComConteudo(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina) {
		return buscarMensagens.buscar(username1, username2, conteudo, pagina);
	}

	@GetMapping("/buscar/recebidas/{username1}/{username2}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarMensagensRecebidasComConteudo(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina) {
		return buscarMensagens.buscar(username1, username2, conteudo, pagina);
	}

	@GetMapping("/buscar/enviadas/{username1}/{username2}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarMensagensEnviadasComConteudo(@PathVariable("username1") String username1, @PathVariable("username2") String username2, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina) {
		return buscarMensagens.buscar(username2, username1, conteudo, pagina);
	}

	@GetMapping("/buscar/usuario/{username}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorUsuarioComConteudo(@PathVariable("username") String username, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina) {
		return buscarMensagemPorUsuario.buscar(username, conteudo, pagina);
	}

	@GetMapping("/buscar/usuario/remetente/{remetente}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorRemetenteComConteudo(@PathVariable("remetente") String remetente, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina){
		return buscarMensagensPorRemetente.buscar(remetente, conteudo, pagina);
	}

	@GetMapping("/buscar/usuario/destinatario/{destinatario}/{conteudo}/{pagina}")
	@ResponseBody
	public Page<Mensagem> buscarPorDestinatarioComConteudo(@PathVariable("destinatario") String destinatario, @PathVariable("conteudo") String conteudo, @PathVariable("pagina") int pagina){
		return buscarMensagensPorDestinatario.buscar(destinatario, conteudo, pagina);
	}
}
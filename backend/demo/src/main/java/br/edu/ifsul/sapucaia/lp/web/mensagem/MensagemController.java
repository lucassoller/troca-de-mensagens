package br.edu.ifsul.sapucaia.lp.web.mensagem;

import java.nio.file.attribute.UserPrincipal;
import java.security.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.dominio.dto.UsuarioDto;
import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagemPorUsuario;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorPalavrasChave;
import br.edu.ifsul.sapucaia.lp.service.mensagem.BuscarMensagensPorRemetente;
import br.edu.ifsul.sapucaia.lp.service.mensagem.ExcluirMensagemService;

import com.example.demo.Mensagem;

import Repository.IMensagemRepository;
import Service.BuscarMensagemPorIdService;
//import Service.BuscarMensagemPorUsuario;
import Service.SalvarMensagemService;

@RequestMapping("/post")
@RestController
public class MensagemController {

	@Autowired
	private BuscarMensagemPorUsuario buscarMensagemPorUsuario;

	@Autowired 
	private BuscarMensagensPorPalavrasChave buscarMensagensPorPalavrasChave;

	@Autowired
	private BuscarMensagensPorRemetente buscarMensagensPorRemetente;

	@Autowired
	private ExcluirMensagemService excluirMensagemService;

	@Autowired
	private SalvarMensagemService salvarMensagemService;


	@PostMapping("/post/save")
	@ResponseBody
	// mandar para as service de salvar mensagem
	public void salvar(Mensagem mensagem) {
		salvarMensagemService(mensagem);
	}
	// SalvarMensagemService salvarMensagemService;

	// @Autowired
	// BuscarMensagemPorIdService buscarMensagemPorIdService;
	@GetMapping("/post/find/{ID}")
	@ResponseBody
	public Mensagem buscarPorId(@PathVariable("ID") int id) {
		return (Mensagem) mr.findById(id);
	}

	// @Autowired
	// BuscarMensagemPorUsuario buscarMensagemPorUsuario;
	@GetMapping("/post/find/{USUARIO}")
	@ResponseBody
	public String buscarPorUsuario(Usuario usuario) {
		return mr.findByRemetente(usuario);
	}

	@GetMapping("/post/listAll")
	@ResponseBody
	public List<Mensagem> listarTodas (){
		return mr.findAll();
	}
	
	@PostMapping("/post/delete")
    public String delete(@RequestParam("id") Integer id, Model model) {

        Mensagem mensagem = mr.findOne(id);

        mr.delete(mensagem);

        Iterable<Mensagem> mensagens = mr.findAll();

        model.addAttribute("mensagens", mensagem);

        return "listaMensagens";

    }
//	@GetMapping("/amigos")
//	public List<Mensagem> listarMensagemDeAmigos(@AuthenticationPrincipal UserPrincipal userPrincipal) {
//	return mensagemRepository.findAll(userPrincipal.getId());
//	}

//	@GetMapping("/usuario/{id}")
//	public List<Mensagem> listarMensagemDoUsuario(@PathVariable("id") Long id,
//			@AuthenticationPrincipal UserPrincipal userPrincipal) {
//		return buscarMensagemPorUsuario.buscar(id);
//	}

//	@GetMapping("/{id}")
//	public Mensagem buscarPorId(@PathVariable("id") Long id,
//			@AuthenticationPrincipal UserPrincipal userPrincipal) {
//		return mensagemRepository.queryById(id);
//}
}
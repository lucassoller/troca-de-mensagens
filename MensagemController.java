package com.example.demo;

import java.nio.file.attribute.UserPrincipal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Response.MensagemResponse;
import Service.BuscarMensagemPorIdService;
import Service.BuscarMensagemPorUsuario;
import Service.SalvarMensagemService;

@RequestMapping("/post")
@RestController
public class MensagemController {

	@Autowired
	SalvarMensagemService salvarMensagemService;

	@Autowired
	BuscarMensagemPorIdService buscarMensagemPorIdService;

	@Autowired
	BuscarMensagemPorUsuario buscarMensagemPorUsuario;

	@Autowired
	MensagemRepository mensagemRepository;

	@GetMapping("/amigos")
	public List<MensagemResponse> listarMensagemDeAmigos(@AuthenticationPrincipal UserPrincipal userPrincipal) {
		return mensagemRepository.findAll(userPrincipal.getId());
	}

	@GetMapping("/usuario/{id}")
	public List<MensagemResponse> listarMensagemDoUsuario(@PathVariable("id") Long id,
			@AuthenticationPrincipal UserPrincipal userPrincipal) {
		return buscarMensagemPorUsuario.buscar(id);
	}

	@GetMapping("/{id}")
	public MensagemResponse buscarPorId(@PathVariable("id") Long id,
			@AuthenticationPrincipal UserPrincipal userPrincipal) {
		return mensagemRepository.queryById(id);
	}
}
package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import DTO.UsuarioDto;
import Service.SalvarUsuarioService;

@RequestMapping("public/registro")
@RestController
public class CadastroController {

    @Autowired
    private SalvarUsuarioService salvarUsuarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void salvar(@RequestBody UsuarioDto usuarioDto){
        salvarUsuarioService.salvar(usuarioDto);
    }
}

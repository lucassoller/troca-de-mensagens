package com.example.demo;

import java.nio.file.attribute.UserPrincipal;
import java.util.Optional;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Repository.UsuarioRepository;

@Service
public class CustomUserDetailsService {

	@Autowired
	UsuarioRepository usuarioRepository;

//	    public UserDetails loadUserByUsername(String username) {
//	        Usuario usuario = getUser(() -> usuarioRepository.findByEmail(username));
//	        return UserPrincipal.create(usuario);
//	    }

//	    public UserDetails loadUserById(Long id) {
// Usuario usuario = getUser(() -> usuarioRepository.findById(id));
//	        return UserPrincipal.create(usuario);
//	    }

//	    private Usuario getUser(Supplier<Optional<Usuario>> supplier) {
//	        return supplier.get().orElseThrow(() ->
//	            new UsernameNotFoundException("Usuário não cadastrado")
//	        );
//	    }
}

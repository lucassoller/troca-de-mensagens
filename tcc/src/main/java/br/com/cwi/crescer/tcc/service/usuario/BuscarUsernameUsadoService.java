package br.com.cwi.crescer.tcc.service.usuario;

import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cwi.crescer.tcc.dominio.Usuario;
import br.com.cwi.crescer.tcc.repository.IUsuarioRepository;


@Service
public class BuscarUsernameUsadoService {
	@Autowired
	IUsuarioRepository usuarioRepository;

	public void buscar(String username) {
		if (Objects.isNull(username)) {
			throw new IllegalArgumentException("O nome de usuário não pode estar em branco");
		}

		Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
		if(usuario.isPresent()){
			throw new IllegalArgumentException("O nome de usuário já está em uso");
		}
	}
}

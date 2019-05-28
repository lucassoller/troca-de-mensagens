package br.com.cwi.crescer.tcc.service.usuario;

import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cwi.crescer.tcc.dominio.Usuario;
import br.com.cwi.crescer.tcc.repository.IUsuarioRepository;
import br.com.cwi.crescer.tcc.security.password.Criptografia;

@Service
public class BuscarPorUsernameESenhaService {
	@Autowired
	IUsuarioRepository usuarioRepository;

	public Usuario buscar(String username, String senha) {
		if (Objects.isNull(username)) {
			throw new IllegalArgumentException("O nome de usuário não pode estar em branco");
		}

		if (Objects.isNull(senha)) {
			throw new IllegalArgumentException("A senha não pode estar em branco");
		}

		return usuarioRepository.findByUsernameAndSenha(username, senha)
				.orElseThrow(() -> new IllegalArgumentException("Nome de usuário ou senha incorretos"));
	}
}

package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Usuario;
import com.example.demo.UsuarioRepository;

@Service
public class BuscarPorEmailESenhaService {
	@Autowired
	UsuarioRepository usuarioRepository;

	public Usuario buscar(String email, String senha) {
		if (Objects.isNull(email)) {
			throw new IllegalArgumentException("O e-mail não pode estar em branco");
		}

		if (Objects.isNull(senha)) {
			throw new IllegalArgumentException("A senha não pode estar em branco");
		}

		return usuarioRepository.findByEmailAndSenha(email, senha)
				.orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
	}
}

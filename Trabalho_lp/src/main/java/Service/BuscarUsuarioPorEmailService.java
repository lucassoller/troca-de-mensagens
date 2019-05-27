package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Usuario;

import Repository.UsuarioRepository;

@Service
public class BuscarUsuarioPorEmailService {
	@Autowired
	UsuarioRepository usuarioRepository;

	public Usuario buscar(String email) {
		if (Objects.isNull(email)) {
			throw new IllegalArgumentException("O e-mail não pode estar em branco");
		}

		return usuarioRepository.findByEmail(email)
				.orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
	}
}
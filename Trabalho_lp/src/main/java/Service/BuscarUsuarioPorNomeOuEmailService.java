package Service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Usuario;

import Repository.UsuarioRepository;

@Service
public class BuscarUsuarioPorNomeOuEmailService {
	@Autowired
	UsuarioRepository usuarioRepository;

	public List<Usuario> buscar(String nomeCompletoOuEmail) {

		if (Objects.isNull(nomeCompletoOuEmail) || nomeCompletoOuEmail.isEmpty()) {
			throw new IllegalArgumentException("O nome não pode estar em branco");
		}

		List<Usuario> usuarios = usuarioRepository.findByNomeCompletoOrEmail(nomeCompletoOuEmail);
		if (usuarios.isEmpty()) {
			throw new IllegalArgumentException("Nenhum resultado encontrado");
		}

		return usuarios;
	}
}

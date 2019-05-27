package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Criptografia;
import com.example.demo.Usuario;
import com.example.demo.UsuarioRepository;

import DTO.UsuarioDto;

@Service
public class SalvarUsuarioService {
	@Autowired
	UsuarioRepository usuarioRepository;

	@Autowired
	BuscarEmailUsadoService buscarEmailUsadoService;

	public void salvar(UsuarioDto usuarioDto) {
		if (Objects.isNull(usuarioDto)) {
			throw new IllegalArgumentException();
		}
		if (Objects.isNull(usuarioDto.getNomeCompleto()) || usuarioDto.getNomeCompleto().isEmpty()) {
			throw new IllegalArgumentException("O nome não pode estar em branco");
		}
		if (Objects.isNull(usuarioDto.getEmail()) || usuarioDto.getEmail().isEmpty()) {
			throw new IllegalArgumentException("O e-mail não pode estar em branco");
		}
		if (Objects.isNull(usuarioDto.getSenha()) || usuarioDto.getSenha().isEmpty()) {
			throw new IllegalArgumentException("A senha não pode estar em branco");
		}
		if (usuarioRepository.findByEmail(usuarioDto.getEmail()).isPresent()) {
			throw new IllegalArgumentException("Este e-mail já está em uso");
		}

		Usuario usuario = new Usuario();

		usuario.setNome(usuarioDto.getNomeCompleto());
		usuario.setEmail(usuarioDto.getEmail());
		usuario.setNome(usuarioDto.getApelido());
		usuario.setUrl(usuarioDto.getImagem());

		Criptografia criptografia = new Criptografia();
		usuario.setSenha(criptografia.criptografarSenha(usuarioDto.getSenha()));
		usuarioRepository.save(usuario);
	}
}
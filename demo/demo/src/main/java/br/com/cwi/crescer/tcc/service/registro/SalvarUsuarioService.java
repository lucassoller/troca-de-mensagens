package br.com.cwi.crescer.tcc.service.registro;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cwi.crescer.tcc.dominio.Usuario;
import br.com.cwi.crescer.tcc.repository.IUsuarioRepository;
import br.com.cwi.crescer.tcc.security.password.Criptografia;
import br.com.cwi.crescer.tcc.service.usuario.BuscarUsernameUsadoService;

@Service
public class SalvarUsuarioService {
	@Autowired
	IUsuarioRepository usuarioRepository;

	@Autowired
	BuscarUsernameUsadoService buscarUsernameUsadoService;

	public void salvar(Usuario usuario) {
		if (Objects.isNull(usuario)) {
			throw new IllegalArgumentException();
		}
		if (Objects.isNull(usuario.getUsername()) || usuario.getUsername().isEmpty()) {
			throw new IllegalArgumentException("O nome de usuário não pode estar em branco");
		}
		if (Objects.isNull(usuario.getSenha()) || usuario.getSenha().isEmpty()) {
			throw new IllegalArgumentException("A senha não pode estar em branco");
		}
		
		buscarUsernameUsadoService.buscar(usuario.getUsername());

		Criptografia criptografia = new Criptografia();
		usuario.setSenha(criptografia.criptografarSenha(usuario.getSenha()));
		usuarioRepository.save(usuario);
	}
}
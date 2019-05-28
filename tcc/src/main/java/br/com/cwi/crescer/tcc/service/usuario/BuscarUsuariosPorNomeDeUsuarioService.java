package br.com.cwi.crescer.tcc.service.usuario;

import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cwi.crescer.tcc.dominio.Usuario;
import br.com.cwi.crescer.tcc.repository.IUsuarioRepository;

@Service
public class BuscarUsuariosPorNomeDeUsuarioService {
	@Autowired
	IUsuarioRepository usuarioRepository;

	public List<Usuario> buscar(String username) {
		if (Objects.isNull(username)) {
			throw new IllegalArgumentException("O nome de usuário não pode estar em branco");
		}

		List<Usuario> usuarios = usuarioRepository.findAllByUsernameLike(username);
		if(usuarios.size() == 0){
			throw new IllegalArgumentException("Nenhum usuário foi encontrado");
		}else{
			return usuarios;
		}
	}
}
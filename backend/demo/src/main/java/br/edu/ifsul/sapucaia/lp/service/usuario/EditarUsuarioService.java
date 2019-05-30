package br.edu.ifsul.sapucaia.lp.service.usuario;

import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import antlr.StringUtils;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IUsuarioRepository;

@Service
public class EditarUsuarioService{

@Autowired
	IUsuarioRepository usuarioRepository;

	@Autowired
	BuscarUsernameUsadoService buscarUsernameUsadoService;

public void alterarUsuario(Usuario usuario){
	Usuario usuario = usuarioRepository.getUsuario();
	usuario.setSenha(edicaoDto.getSenha);
if(!StringUtils.isEmpty(usuario.getSenha()))
		 usuario.setSenha(new BCryptPasswordEncoder().encode(usuarioModel.getSenha()));
 
	usuario.setFoto(edicaoDto.getFoto);
	usuarioRepository.save(usuario);
}
}		

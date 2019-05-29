package br.edu.ifsul.sapucaia.lp.service.usuario;

import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import antlr.StringUtils;
import br.edu.ifsul.sapucaia.lp.dominio.Usuario;
import br.edu.ifsul.sapucaia.lp.repository.IUsuarioRepository;

@Service
public class RemoverUsuarioService {
    @Autowired
    IUsuarioRepository usuarioRepository;

    @Autowired
    BuscarUsuarioPorUsernameService buscarUsuarioPorUsernameService;

    public void remover(String username){
        if(Objects.isNull(username)){
            throw new IllegalArgumentException("O nome de usuário não pode estar em branco");
        }

        Usuario usuarioParaRemover = buscarUsuarioPorUsernameService.buscar(username);
        usuarioRepository.delete(usuarioParaRemover);
    }
}

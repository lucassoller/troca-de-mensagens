package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Usuario;

import Repository.UsuarioRepository;

@Service
public class BuscarUsuarioPorIdService {
    @Autowired
    UsuarioRepository usuarioRepository;
    public Usuario buscar(Long id){
        if(Objects.isNull(id)){
            throw new IllegalArgumentException("O id não pode estar em branco");
        }
      // return usuarioRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Usuário não encontrado"));
		return null; // p nao dar erro
	
    }
}
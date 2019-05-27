package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.UsuarioRepository;
import com.example.demo.UsuarioResponse;

@Service
public class BuscarUsuarioResponsePorIdService {
    @Autowired
    UsuarioRepository usuarioRepository;
    public UsuarioResponse buscar(Long id){
        if(Objects.isNull(id)){
            throw new IllegalArgumentException("O id não pode estar em branco");
        }
        return usuarioRepository.queryById(id).orElseThrow(()-> new IllegalArgumentException("Usuário não encontrado"));
    }
}
package Service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.MensagemRepository;
import com.example.demo.Usuario;

import Response.MensagemResponse;

@Service
public class BuscarMensagemPorUsuario {
    @Autowired
    MensagemRepository mensagemRepository;

    @Autowired
    BuscarUsuarioPorIdService buscarUsuarioPorIdService;

    public List<MensagemResponse> buscar(Long id){

        if(Objects.isNull(id)){
            throw new IllegalArgumentException("O id não pode estar em branco");
        }

        Usuario usuario = buscarUsuarioPorIdService.buscar(id);

        return mensagemRepository.findByUsuario(usuario.getId());
    }
}
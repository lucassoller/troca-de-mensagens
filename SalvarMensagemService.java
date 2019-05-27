package Service;

import java.security.Timestamp;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Mensagem;
import com.example.demo.MensagemRepository;
import com.example.demo.Usuario;
import com.example.demo.UsuarioPrincipal;

import DTO.MensagemDto;

@Service
public class SalvarMensagemService {
    @Autowired
    MensagemRepository mensagemRepository;

    @Autowired
    BuscarMensagemPorIdService buscarMensagemPorIdService;

    @Autowired
    BuscarUsuarioPorIdService buscarUsuarioPorIdService;
    public void salvar(MensagemDto mensagemDto, UsuarioPrincipal usuarioPrincipal){

        if(Objects.isNull(mensagemDto.getPostagem()) || mensagemDto.getPostagem().isEmpty()){
            throw new IllegalArgumentException("O texto não pode ficar em branco");
        }

        UsuarioPrincipal usuarioPrincipal1;
		Usuario usuario = buscarUsuarioPorIdService.buscar(usuarioPrincipal1.getId());

        Mensagem mensagem = new Mensagem();
        mensagem.setDataDeEnvio(DataDeEnvio);
        mensagem.setPostagem(mensagemDto.getPostagem());
        mensagem.setRemetente(remetente);
        mensagemRepository.save(mensagem);
    }

}
package Service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Mensagem;

import Repository.MensagemRepository;

@Service
public class BuscarMensagemPorIdService {
	@Autowired
	MensagemRepository mensagemRepository;

	public Mensagem buscar(Long id) {

		if (Objects.isNull(id)) {
			throw new IllegalArgumentException("O id não pode estar em branco");
		}
//		return MensagemRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Post não encontrado"));
		return null; // p nao dar erro
	}
}

// package br.com.cwi.crescer.tcc.service.mensagem;

// import java.util.Objects;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import br.com.cwi.crescer.tcc.dominio.Mensagem;
// import br.com.cwi.crescer.tcc.repository.IMensagemRepository;

// @Service
// public class BuscarMensagemPorIdService {
// 	@Autowired
// 	IMensagemRepository mensagemRepository;

// 	public Mensagem buscar(Long id) {

// 		if (Objects.isNull(id)) {
// 			throw new IllegalArgumentException("O id não pode estar em branco");
// 		}
// 		return mensagemRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Post não encontrado"));
// 	}
// }

// package br.edu.ifsul.sapucaia.lp.service.mensagem;

// import java.util.Objects;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;
// import br.edu.ifsul.sapucaia.lp.repository.IMensagemRepository;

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

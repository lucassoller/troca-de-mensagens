// package br.com.cwi.crescer.tcc.service.mensagem;

// import java.util.List;
// import java.util.Objects;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import br.com.cwi.crescer.tcc.dominio.Mensagem;
// import br.com.cwi.crescer.tcc.dominio.Usuario;
// import br.com.cwi.crescer.tcc.repository.IMensagemRepository;

// @Service
// public class BuscarMensagemPorUsuario {
//     @Autowired
//     IMensagemRepository mensagemRepository;

//     @Autowired
//     BuscarUsuarioPorIdService buscarUsuarioPorIdService;

//     public List<Mensagem> buscar(Long id){

//         if(Objects.isNull(id)){
//             throw new IllegalArgumentException("O id não pode estar em branco");
//         }

//         Usuario usuario = buscarUsuarioPorIdService.buscar(id);
// 		// return null; // p nao dar erro

//        return mensagemRepository.findByUsuario(usuario.getId());
//     }
// }
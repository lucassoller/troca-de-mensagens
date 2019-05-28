// package br.com.cwi.crescer.tcc.service.mensagem;

// import java.security.Timestamp;
// import java.util.Objects;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import br.com.cwi.crescer.tcc.dominio.Mensagem;
// import br.com.cwi.crescer.tcc.repository.IMensagemRepository;
// import br.com.cwi.crescer.tcc.security.UserPrincipal;

// @Service
// public class SalvarMensagemService {
//     @Autowired
//     IMensagemRepository mensagemRepository;

//     @Autowired
//     BuscarMensagemPorIdService buscarMensagemPorIdService;

//     @Autowired
//     BuscarUsuarioPorIdService buscarUsuarioPorIdService;
//     public void salvar(Mensagem mensagem, UserPrincipal usuarioPrincipal){

//         if(Objects.isNull(mensagemDto.getPostagem()) || mensagemDto.getPostagem().isEmpty()){
//             throw new IllegalArgumentException("O texto não pode ficar em branco");
//         }

// 		UsuarioPrincipal usuarioPrincipal1 = null;
// 		Usuario usuario = buscarUsuarioPorIdService.buscar(usuarioPrincipal1.getId());

//         Mensagem mensagem = new Mensagem();
// //        mensagem.setDataDeEnvio(DataDeEnvio);
//  //       mensagem.setPostagem(mensagemDto.getPostagem());
//    //     mensagem.setRemetente(remetente);
//         mensagemRepository.save(mensagem);
//     }

// }
package Service;

import java.util.Objects;

import javax.annotation.Resource.AuthenticationType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Criptografia;
import com.example.demo.Usuario;

import DTO.LoginRequestDto;
import DTO.LoginResponseDto;

@Service
public class LoginService {

    @Autowired
    BuscarUsuarioPorEmailService buscarUsuarioPorEmailService;

    @Autowired
    AuthenticationType authenticationService;

    public LoginResponseDto logar (LoginRequestDto loginRequestDto){
        String email = loginRequestDto.getEmail();

        String senha = loginRequestDto.getSenha();

        if(Objects.isNull(email) || email.isEmpty()){
            throw new IllegalArgumentException("O e-mail não pode estar em branco");
        }
        if(Objects.isNull(senha) || senha.isEmpty()){
            throw new IllegalArgumentException("A senha não pode estar em branco");
        }

        Criptografia criptografia = new Criptografia();

        Usuario usuario = buscarUsuarioPorEmailService.buscar(email);

        if(!criptografia.senhaIgual(senha, usuario.getSenha())){
            throw new IllegalArgumentException("Senha incorreta");
        }

        String token = authenticationService.authenticate(email, usuario.getSenha());

        return new LoginResponseDto(email, token, usuario.getId());
    }
}
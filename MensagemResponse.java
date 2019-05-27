package Response;

import java.sql.Timestamp;

public interface MensagemResponse {
	Integer getId();

	Timestamp getDataDeEnvio();

	String getPostagem();

	UsuarioResponse getUsuario();
}
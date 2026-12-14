package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.TokenData;
import pe.nom.charlygastelo.app.authservice.domain.model.User;

public interface TokenRepositoryPort {

    String generateAccessToken(User user);

    boolean isValid(String token);

    long getExpirationTime();

    TokenData readToken(String token);

    String generateInternalToken(String serviceName);
}

package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.User;

public interface JwtTokenRepositoryPort {

    String generateAccessToken(User user);

    boolean isValid(String token);

    long getExpirationTime();



}

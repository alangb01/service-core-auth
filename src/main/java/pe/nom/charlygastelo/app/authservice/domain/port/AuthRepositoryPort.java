package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.ValidateResponse;
import reactor.core.publisher.Mono;

public interface AuthRepositoryPort {
    Mono<ValidateResponse> validate(String token);
}

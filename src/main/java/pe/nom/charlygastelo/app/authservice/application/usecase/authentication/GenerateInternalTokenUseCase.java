package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;

@Service
@RequiredArgsConstructor
public class GenerateInternalTokenUseCase {

    private final TokenRepositoryPort tokenRepository;


    public String execute(String serviceName) {
        return tokenRepository.generateInternalToken(serviceName);
    }
}

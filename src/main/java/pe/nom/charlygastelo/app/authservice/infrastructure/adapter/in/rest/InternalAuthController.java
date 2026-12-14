package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.GenerateInternalTokenUseCase;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.ValidateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.InternalTokenResponse;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.ValidateResponse;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/internal/auth")
@RequiredArgsConstructor
@Slf4j
public class InternalAuthController {
    private final GenerateInternalTokenUseCase generateInternalTokenUseCase;
    private final AuthenticateUserUseCase authenticationUseCase;
    @PostMapping("/token")
    public Mono<InternalTokenResponse> generateToken(
            @RequestHeader("X-Service-Name") String serviceName
    ) {
        String token = generateInternalTokenUseCase.execute(serviceName);
        log.debug("[AUTH-INTERNAL] Generated internal {} token {}", serviceName, token);

        return Mono.just(new InternalTokenResponse(token, "INTERNAL"));
    }

    @PostMapping("/validate")
    public Mono<ResponseEntity<ValidateResponse>> validateToken(
            @RequestBody ValidateRequest request
    ) {
        log.debug("[AUTH-INTERNAL] Generated internal validando token {}", request.token());

        return authenticationUseCase.validateToken(request.token()).map(data -> new ValidateResponse(
                true, data.userId(), data.customerId(), data.roles()
        )).map(validateResponse -> ResponseEntity.ok().body(validateResponse));
    }
}

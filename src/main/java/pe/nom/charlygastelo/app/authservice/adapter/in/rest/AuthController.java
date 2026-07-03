package pe.nom.charlygastelo.app.authservice.adapter.in.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.adapter.in.rest.dto.request.LoginRequest;
import pe.nom.charlygastelo.app.authservice.adapter.in.rest.dto.response.TokenResponse;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final AuthenticateUserUseCase authenticationUseCase;

    @PostMapping("/login")
    public Mono<TokenResponse> login(
            @RequestBody LoginRequest request) {
        return authenticationUseCase.getTokenCredential(
                request.username(),
                request.password()
        ).doOnSubscribe(sub -> log.debug("[AUTH-CONTROLLER] Login request received"))
        .map(tokenCred -> new TokenResponse(tokenCred.token(), tokenCred.type()));
    }

}

package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.GetTokenCredentialUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.user.CreateUserUseCase;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.LoginRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.UserCreateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.ValidateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.TokenResponse;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.UserResponse;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.ValidateResponse;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/auth")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final AuthenticateUserUseCase authenticationUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final GetTokenCredentialUseCase getTokenCredentialUseCase;

    @PostMapping("/login")
    public Mono<TokenResponse> login(
            @RequestBody LoginRequest request) {
        return getTokenCredentialUseCase.execute(
                request.username(),
                request.password()
        ).doOnSubscribe(sub -> log.debug("[AUTH-CONTROLLER] Login request received"))
        .map(tokenCred -> new TokenResponse(tokenCred.token(), tokenCred.type()));
    }

    @PostMapping("/register")
    public Mono<ResponseEntity<UserResponse>> create(@RequestBody UserCreateRequest request) {
        return createUserUseCase.execute(request.username(), request.password(), request.customerId())
                .map(u -> new UserResponse(u.id(), u.username(), u.roles(), u.customerId()))
                .map(ResponseEntity::ok);
    }


    @PostMapping("/validate")
    public Mono<ResponseEntity<ValidateResponse>> validate(@RequestBody ValidateRequest request) {

        return authenticationUseCase.validateToken(request.token()).map(data -> new ValidateResponse(
                true, data.userId(), data.customerId(), data.roles()
        )).map(validateResponse -> ResponseEntity.ok().body(validateResponse));
    }
}

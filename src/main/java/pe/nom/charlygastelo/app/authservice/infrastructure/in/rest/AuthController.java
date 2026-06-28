package pe.nom.charlygastelo.app.authservice.infrastructure.in.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.user.CreateUserUseCase;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.LoginRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.LoginResponse;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.RegisterUserRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.UserResponse;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final CreateUserUseCase registerUseCase;
    private final AuthenticateUserUseCase loginUseCase;

    public AuthController(CreateUserUseCase registerUseCase,
                          AuthenticateUserUseCase loginUseCase) {
        this.registerUseCase = registerUseCase;
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/register")
    public Mono<UserResponse> register(@RequestBody RegisterUserRequest request) {
        return registerUseCase.execute(request.username(), request.password())
                .map(u -> new UserResponse(u.id(), u.username(), u.role()));
    }

    @PostMapping("/login")
    public Mono<LoginResponse> login(
            @RequestBody LoginRequest request) {
        return loginUseCase.execute(request);
    }

}

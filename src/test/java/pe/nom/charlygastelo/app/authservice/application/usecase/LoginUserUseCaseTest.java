package pe.nom.charlygastelo.app.authservice.application.usecase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCrypt;

import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.adapter.in.rest.dto.request.LoginRequest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class LoginUserUseCaseTest {

    private final UserRepositoryPort userService = org.mockito.Mockito.mock(UserRepositoryPort.class);
    private final JwtTokenRepositoryPort tokenService = org.mockito.Mockito.mock(JwtTokenRepositoryPort.class);
    private final AuthenticateUserUseCase useCase = new AuthenticateUserUseCase(userService, tokenService);

    @Test
    void shouldLoginSuccessfullyWhenCredentialsAreValid() {
        String passwordHash = BCrypt.hashpw("secret", BCrypt.gensalt());
        User user = new User("1", "charly", passwordHash, "USER");

        when(userService.findByUsername("charly")).thenReturn(Mono.just(user));
        when(tokenService.generateAccessToken(user)).thenReturn("jwt-token");

        LoginRequest request = new LoginRequest("charly", "secret");

        StepVerifier.create(useCase.getTokenCredential(request))
                .assertNext(response -> {
                    assertThat(response.accessToken()).isEqualTo("jwt-token");
                    assertThat(response.tokenType()).isEqualTo("Bearer");
                    assertThat(response.expiresIn()).isEqualTo(tokenService.getExpirationTime());
                })
                .verifyComplete();
    }

    @Test
    void shouldReturnNotFoundWhenUserDoesNotExist() {
        when(userService.findByUsername("charly")).thenReturn(Mono.empty());

        LoginRequest request = new LoginRequest("charly", "secret");

        StepVerifier.create(useCase.getTokenCredential(request))
                .expectErrorSatisfies(error -> {
                    assertThat(error).isInstanceOf(AuthException.class);

                    AuthException authException = (AuthException) error;
                    assertThat(authException.code()).isEqualTo("AUTH-404");
                    assertThat(authException.getMessage()).isEqualTo("User not found");
                })
                .verify();
    }

    @Test
    void shouldReturnUnauthorizedWhenPasswordIsInvalid() {
        String passwordHash = BCrypt.hashpw("valid-password", BCrypt.gensalt());
        User user = new User("1", "charly", passwordHash, "USER");

        when(userService.findByUsername("charly")).thenReturn(Mono.just(user));

        LoginRequest request = new LoginRequest("charly", "wrong-password");

        StepVerifier.create(useCase.getTokenCredential(request))
                .expectErrorSatisfies(error -> {
                    assertThat(error).isInstanceOf(AuthException.class);

                    AuthException authException = (AuthException) error;
                    assertThat(authException.code()).isEqualTo("AUTH-401");
                    assertThat(authException.getMessage()).isEqualTo("Invalid credentials");
                })
                .verify();
    }
}
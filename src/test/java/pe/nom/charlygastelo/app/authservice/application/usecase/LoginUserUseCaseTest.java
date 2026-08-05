package pe.nom.charlygastelo.app.authservice.application.usecase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCrypt;

import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.GetTokenCredentialUseCase;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;
//
//class LoginUserUseCaseTest {
//
//    private final UserRepositoryPort userService = org.mockito.Mockito.mock(UserRepositoryPort.class);
//    private final TokenRepositoryPort tokenService = org.mockito.Mockito.mock(TokenRepositoryPort.class);
//    private final AuthenticateUserUseCase authenticateUserUseCase = org.mockito.Mockito.mock(AuthenticateUserUseCase.class);
//    private final GetTokenCredentialUseCase getTokenCredentialUseCase = new GetTokenCredentialUseCase(userService, tokenService, authenticateUserUseCase);
//
//    @Test
//    void shouldLoginSuccessfullyWhenCredentialsAreValid() {
//        String passwordHash = BCrypt.hashpw("secret", BCrypt.gensalt());
//        User user = new User("1", "charly", passwordHash, List.of("USER"),"customerId");
//
//        when(userService.findByUsername("charly")).thenReturn(Mono.just(user));
//        when(tokenService.generateAccessToken(user)).thenReturn("jwt-token");
//
//
//        StepVerifier.create(getTokenCredentialUseCase.execute("charly", "secret"))
//                .assertNext(response -> {
//                    assertThat(response.token()).isEqualTo("jwt-token");
//                    assertThat(response.type()).isEqualTo("Bearer");
//                    assertThat(response.expiresIn()).isEqualTo(tokenService.getExpirationTime());
//                })
//                .verifyComplete();
//    }
//
//    @Test
//    void shouldReturnNotFoundWhenUserDoesNotExist() {
//        when(userService.findByUsername("charly")).thenReturn(Mono.empty());
//
//
//        StepVerifier.create(getTokenCredentialUseCase.execute("charly", "secret"))
//                .expectErrorSatisfies(error -> {
//                    assertThat(error).isInstanceOf(AuthException.class);
//
//                    AuthException authException = (AuthException) error;
//                    assertThat(authException.code()).isEqualTo("AUTH-404");
//                    assertThat(authException.getMessage()).isEqualTo("User not found");
//                })
//                .verify();
//    }
//
//    @Test
//    void shouldReturnUnauthorizedWhenPasswordIsInvalid() {
//        String passwordHash = BCrypt.hashpw("valid-password", BCrypt.gensalt());
//        User user = new User("1", "charly", passwordHash, List.of("USER"),"customerId");
//
//        when(userService.findByUsername("charly")).thenReturn(Mono.just(user));
//
//        StepVerifier.create(getTokenCredentialUseCase.execute("charly", "wrong-password"))
//                .expectErrorSatisfies(error -> {
//                    assertThat(error).isInstanceOf(AuthException.class);
//
//                    AuthException authException = (AuthException) error;
//                    assertThat(authException.code()).isEqualTo("AUTH-401");
//                    assertThat(authException.getMessage()).isEqualTo("Invalid credentials");
//                })
//                .verify();
//    }
//}
package pe.nom.charlygastelo.app.authservice.application.usecase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import pe.nom.charlygastelo.app.authservice.application.usecase.user.CreateUserUseCase;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.document.UserDocument;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

class RegisterUserUseCaseTest {

    private final UserRepositoryPort userService = org.mockito.Mockito.mock(UserRepositoryPort.class);
    private final CreateUserUseCase useCase = new CreateUserUseCase(userService);

    @Test
    void shouldRegisterUserWhenUsernameDoesNotExist() {
        when(userService.findByUsername("charly")).thenReturn(Mono.empty());
        when(userService.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User user = invocation.getArgument(0);
                    return Mono.just(user.withId("user-id"));
                });

        StepVerifier.create(useCase.execute("charly", "secret","customerId"))
                .assertNext(user -> {
                    assertThat(user.id()).isEqualTo("user-id");
                    assertThat(user.username()).isEqualTo("charly");
                    assertThat(user.roles()).contains("USER");
                    assertThat(user.passwordHash()).isNotEqualTo("secret");
                    assertThat(user.passwordHash()).startsWith("$2");
                })
                .verifyComplete();
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userService).save(captor.capture());

        User savedUser = captor.getValue();
        assertThat(savedUser.id()).isNull();
        assertThat(savedUser.username()).isEqualTo("charly");
        assertThat(savedUser.roles()).contains("USER");
    }

    @Test
    void shouldReturnConflictWhenUsernameAlreadyExists() {
        User existingUser = new User("1", "charly", "hash", List.of("USER"),"customerId");

        when(userService.findByUsername("charly")).thenReturn(Mono.just(existingUser));

        StepVerifier.create(useCase.execute("charly", "secret","customerId"))
                .expectErrorSatisfies(error -> {
                    assertThat(error).isInstanceOf(AuthException.class);

                    AuthException authException = (AuthException) error;
                    assertThat(authException.code()).isEqualTo("AUTH-409");
                    assertThat(authException.getMessage()).isEqualTo("Username already exists");
                })
                .verify();
    }
}
package pe.nom.charlygastelo.app.authservice.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

class UserServiceImplTest {

    private final UserRepositoryPort userRepository = mock(UserRepositoryPort.class);

    @Test
    void shouldFindUserByUsername() {
        User user = new User("1", "charly", "hash", List.of("USER"), "customerId");

        when(userRepository.findByUsername("charly")).thenReturn(Mono.just(user));

        StepVerifier.create(userRepository.findByUsername("charly"))
                .assertNext(result -> assertThat(result).isEqualTo(user))
                .verifyComplete();

        verify(userRepository).findByUsername("charly");
    }

    @Test
    void shouldSaveUser() {
        User user = new User(null, "charly", "hash", List.of("USER"), "customerId");
        User savedUser = user.withId("1");

        when(userRepository.save(user)).thenReturn(Mono.just(savedUser));

        StepVerifier.create(userRepository.save(user))
                .assertNext(result -> assertThat(result).isEqualTo(savedUser))
                .verifyComplete();

        verify(userRepository).save(user);
    }
}
package pe.nom.charlygastelo.app.authservice.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.document.UserDocument;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.mapper.UserPersistenceMapper;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class UserRepositoryAdapterTest {

    private final UserReactiveMongoRepository repository = org.mockito.Mockito.mock(UserReactiveMongoRepository.class);
    private final UserRepositoryAdapter adapter = new UserRepositoryAdapter(repository, new UserPersistenceMapper());

    @Test
    void shouldFindUserByUsername() {
        UserDocument document = new UserDocument();
        document.setId("1");
        document.setUsername("charly");
        document.setPasswordHash("hash");
        document.setRole("USER");

        when(repository.findByUsername("charly")).thenReturn(Mono.just(document));

        StepVerifier.create(adapter.findByUsername("charly"))
                .assertNext(user -> {
                    assertThat(user.id()).isEqualTo("1");
                    assertThat(user.username()).isEqualTo("charly");
                    assertThat(user.passwordHash()).isEqualTo("hash");
                    assertThat(user.role()).isEqualTo("USER");
                })
                .verifyComplete();
    }

    @Test
    void shouldSaveUser() {
        User user = new User(null, "charly", "hash", "USER");

        UserDocument savedDocument = new UserDocument();
        savedDocument.setId("1");
        savedDocument.setUsername("charly");
        savedDocument.setPasswordHash("hash");
        savedDocument.setRole("USER");

        when(repository.save(any(UserDocument.class))).thenReturn(Mono.just(savedDocument));

        StepVerifier.create(adapter.save(user))
                .assertNext(savedUser -> {
                    assertThat(savedUser.id()).isEqualTo("1");
                    assertThat(savedUser.username()).isEqualTo("charly");
                    assertThat(savedUser.passwordHash()).isEqualTo("hash");
                    assertThat(savedUser.role()).isEqualTo("USER");
                })
                .verifyComplete();
    }
}
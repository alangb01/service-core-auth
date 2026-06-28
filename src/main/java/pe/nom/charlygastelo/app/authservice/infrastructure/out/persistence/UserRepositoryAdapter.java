package pe.nom.charlygastelo.app.authservice.infrastructure.out.persistence;

import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

public class UserRepositoryAdapter implements UserRepositoryPort {

    private final ReactiveUserMongoRepository repository;

    public UserRepositoryAdapter(ReactiveUserMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return repository.findByUsername(username)
                .map(this::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        return repository.save(toDocument(user))
                .map(this::toDomain);
    }

    private User toDomain(UserDocument d) {
        return new User(d.getId(), d.getUsername(), d.getPasswordHash(), d.getRole());
    }

    private UserDocument toDocument(User u) {
        UserDocument d = new UserDocument();
        d.setId(u.id());
        d.setUsername(u.username());
        d.setPasswordHash(u.passwordHash());
        d.setRole(u.role());
        return d;
    }
}

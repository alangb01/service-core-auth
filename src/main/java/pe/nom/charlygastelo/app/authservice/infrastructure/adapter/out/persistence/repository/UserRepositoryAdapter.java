package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository;

import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.document.UserDocument;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.mapper.UserPersistenceMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserReactiveMongoRepository repository;
    private final UserPersistenceMapper mapper;

    @Override
    public Mono<User> findById(String id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return repository.findByUsername(username)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        UserDocument document = mapper.toDocument(user);
        return repository.save(document)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Flux<User> findAll() {
        return repository.findAll()
                .map(mapper::toDomain);
    }




}

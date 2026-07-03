package pe.nom.charlygastelo.app.authservice.adapter.out.persistence;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.document.UserDocument;
import reactor.core.publisher.Mono;

public interface UserReactiveMongoRepository extends ReactiveMongoRepository<UserDocument, String> {

    Mono<UserDocument> findByUsername(String username);
}

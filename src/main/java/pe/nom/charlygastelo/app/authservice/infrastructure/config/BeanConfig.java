package pe.nom.charlygastelo.app.authservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.mapper.UserPersistenceMapper;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.JwtTokenAdapter;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.UserReactiveMongoRepository;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.UserRepositoryAdapter;

@Configuration
public class BeanConfig {

    @Bean
    public UserRepositoryPort userRepositoryAdapter(UserReactiveMongoRepository repository, UserPersistenceMapper mapper) {
        return new UserRepositoryAdapter(repository, mapper);
    }


    @Bean
    public TokenRepositoryPort jwtTokenServicePort() {
        return new JwtTokenAdapter("SECRET", 1000 * 60 * 10);
    }
}

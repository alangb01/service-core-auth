package pe.nom.charlygastelo.app.authservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.JwtTokenRepository;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.mapper.UserPersistenceMapper;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.UserReactiveMongoRepository;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.UserRepositoryAdapter;

@Configuration
public class BeanConfig {

    @Bean
    public UserRepositoryPort userRepositoryAdapter(UserReactiveMongoRepository repository, UserPersistenceMapper mapper) {
        return new UserRepositoryAdapter(repository, mapper);
    }


    @Bean
    public JwtTokenRepositoryPort jwtTokenServicePort() {
        return new JwtTokenRepository("SECRET", 1000 * 60 * 10);
    }
}

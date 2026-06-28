package pe.nom.charlygastelo.app.authservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.user.CreateUserUseCase;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenServicePort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.service.JwtTokenServiceImpl;
import pe.nom.charlygastelo.app.authservice.infrastructure.out.persistence.ReactiveUserMongoRepository;
import pe.nom.charlygastelo.app.authservice.infrastructure.out.persistence.UserRepositoryAdapter;

@Configuration
public class BeanConfig {

    @Bean
    public UserRepositoryPort userRepositoryAdapter(ReactiveUserMongoRepository repository) {
        return new UserRepositoryAdapter(repository);
    }


    @Bean
    public TokenServicePort jwtTokenServicePort() {
        return new JwtTokenServiceImpl("SECRET", 1000 * 60 * 10);
    }

    @Bean
    public CreateUserUseCase registerUserUseCase(UserRepositoryPort repository) {
        return new CreateUserUseCase(repository);
    }

    @Bean
    public AuthenticateUserUseCase loginUserUseCase(UserRepositoryPort repository,
                                                    TokenServicePort tokenService) {
        return new AuthenticateUserUseCase(repository, tokenService);

    }
}

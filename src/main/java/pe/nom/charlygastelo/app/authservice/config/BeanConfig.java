package pe.nom.charlygastelo.app.authservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.JwtTokenRepository;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.UserReactiveMongoRepository;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.UserRepositoryAdapter;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.mapper.UserPersistenceMapper;
import pe.nom.charlygastelo.app.authservice.application.usecase.authentication.AuthenticateUserUseCase;
import pe.nom.charlygastelo.app.authservice.application.usecase.user.*;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;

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

    @Bean
    public CreateUserUseCase registerUserUseCase(UserRepositoryPort repository) {
        return new CreateUserUseCase(repository);
    }

    @Bean
    public AuthenticateUserUseCase loginUserUseCase(UserRepositoryPort repository,
                                                    JwtTokenRepositoryPort tokenService) {
        return new AuthenticateUserUseCase(repository, tokenService);

    }

    @Bean
    public ListUsersUseCase listUsersUseCase(UserRepositoryPort repository) {
        return new ListUsersUseCase(repository);
    }

    @Bean
    public GetUserUseCase getUserUseCase(UserRepositoryPort repository) {
        return new GetUserUseCase(repository);
    }

    @Bean
    public DeleteUserUseCase deleteUserUseCase(UserRepositoryPort repository) {
        return new DeleteUserUseCase(repository);
    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(UserRepositoryPort repository) {
        return new UpdateUserUseCase(repository);
    }

}

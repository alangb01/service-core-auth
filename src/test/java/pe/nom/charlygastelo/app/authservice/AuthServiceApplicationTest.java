package pe.nom.charlygastelo.app.authservice;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

class AuthServiceApplicationTest {

    @Test
    void shouldRunApplicationFromMainMethod() {
        String[] args = new String[] {};

        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            AuthServiceApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(AuthServiceApplication.class, args));
        }
    }
}
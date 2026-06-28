package pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.handler;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.handler.GlobalExceptionHandler.ErrorResponse;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldHandleUnauthorizedError() {
        ResponseEntity<ErrorResponse> response = handler.handle(
                new AuthException("AUTH-401", "Invalid credentials")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("AUTH-401");
        assertThat(response.getBody().message()).isEqualTo("Invalid credentials");
    }

    @Test
    void shouldHandleNotFoundError() {
        ResponseEntity<ErrorResponse> response = handler.handle(
                new AuthException("AUTH-404", "User not found")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("AUTH-404");
    }

    @Test
    void shouldHandleConflictError() {
        ResponseEntity<ErrorResponse> response = handler.handle(
                new AuthException("AUTH-409", "Username already exists")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("AUTH-409");
    }

    @Test
    void shouldHandleDefaultErrorAsBadRequest() {
        ResponseEntity<ErrorResponse> response = handler.handle(
                new AuthException("AUTH-400", "Bad request")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("AUTH-400");
    }
}
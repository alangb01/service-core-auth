package pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<ErrorResponse> handle(AuthException ex) {

        HttpStatus status = switch (ex.code()) {
            case "AUTH-401" -> HttpStatus.UNAUTHORIZED;
            case "AUTH-404" -> HttpStatus.NOT_FOUND;
            case "AUTH-409" -> HttpStatus.CONFLICT;
            default -> HttpStatus.BAD_REQUEST;
        };

        return ResponseEntity.status(status)
                .body(new ErrorResponse(ex.code(), ex.getMessage()));
    }

    public record ErrorResponse(String code, String message) {
    }
}

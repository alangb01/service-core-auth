package pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto;

public record LoginResponse(String accessToken, String tokenType, long expiresIn) {
}
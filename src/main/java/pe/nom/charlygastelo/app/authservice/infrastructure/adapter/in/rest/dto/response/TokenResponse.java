package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response;

public record TokenResponse(
        String accessToken,
        String tokenType
) {
}
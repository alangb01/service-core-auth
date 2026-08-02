package pe.nom.charlygastelo.app.authservice.domain.model;

public record TokenCredential(
        String token,
        String type,
        long expiresIn
) {
}

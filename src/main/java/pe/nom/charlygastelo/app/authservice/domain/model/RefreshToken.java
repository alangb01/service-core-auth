package pe.nom.charlygastelo.app.authservice.domain.model;

import java.time.Instant;

public record RefreshToken(
        String id,          // UUID del token
        Long userId,        // Usuario dueño
        Instant issuedAt,   // Fecha de emisión
        Instant expiresAt,  // Fecha de expiración
        boolean revoked     // Estado
) {

    // --- Reglas de negocio ---

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    public boolean isActive() {
        return !revoked && !isExpired();
    }

    public RefreshToken revoke() {
        return new RefreshToken(id, userId, issuedAt, expiresAt, true);
    }
}

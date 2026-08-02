package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request;

public record LoginRequest(
        String username,
        String password
) { }
package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response;

public record ErrorResponse(
        String code,
        String message
) { }

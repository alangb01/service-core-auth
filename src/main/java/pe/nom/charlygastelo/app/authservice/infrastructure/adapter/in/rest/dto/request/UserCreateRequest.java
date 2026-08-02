package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request;

public record UserCreateRequest(
        String username,
        String password,
        String customerId
) { }
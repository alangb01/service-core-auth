package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request;

import java.util.List;

public record UserUpdateRequest(
        String username,
        String password,
        List<String> role,
        String customerId
) { }
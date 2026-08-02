package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response;

import java.util.List;

public record UserResponse(
        String id,
        String username,
        List<String> roles,
        String customerId
) { }
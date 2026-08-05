package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response;

import java.util.List;

public record ValidateResponse (
    boolean valid,
    String userId,
    String customerId,
    List<String>roles
) { }

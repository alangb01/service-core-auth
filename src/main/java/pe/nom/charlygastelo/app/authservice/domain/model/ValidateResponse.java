package pe.nom.charlygastelo.app.authservice.domain.model;

import java.util.List;

public record ValidateResponse (
    boolean valid,
    String userId,
    String customerId,
    List<String>roles
) { }

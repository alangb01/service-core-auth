package pe.nom.charlygastelo.app.authservice.domain.model;

import java.util.List;

public record TokenData (
    String userId,
    String customerId,
    List<String> roles
) { }

package pe.nom.charlygastelo.app.authservice.adapter.in.rest.dto.request;

public record UserCreateRequest(String username, String password, String customerId) {
}
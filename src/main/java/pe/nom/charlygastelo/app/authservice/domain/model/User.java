package pe.nom.charlygastelo.app.authservice.domain.model;


import java.util.List;

public record User(
        String id,
        String username,
        String passwordHash,
        List<String> roles,
        String customerId
) {

    public User withId(String id) {
        return new User(id, this.username, this.passwordHash, this.roles, this.customerId);
    }
}

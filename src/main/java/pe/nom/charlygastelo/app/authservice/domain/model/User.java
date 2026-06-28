package pe.nom.charlygastelo.app.authservice.domain.model;


public record User(
        String id,
        String username,
        String passwordHash,
        String role
) {

    public User withId(String id) {
        return new User(id, this.username, this.passwordHash, this.role);
    }
}

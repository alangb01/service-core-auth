package pe.nom.charlygastelo.app.authservice.infrastructure.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Document("users")
@Getter
@Setter
public class UserDocument {

    @Id
    private String id;
    private String username;
    private String passwordHash;
    private String role;

    // getters y setters
}

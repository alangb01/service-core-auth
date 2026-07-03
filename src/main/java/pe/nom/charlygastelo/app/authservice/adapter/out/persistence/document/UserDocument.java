package pe.nom.charlygastelo.app.authservice.adapter.out.persistence.document;

import java.util.List;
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
    private List<String> role;
    private String customerId;

    // getters y setters
}

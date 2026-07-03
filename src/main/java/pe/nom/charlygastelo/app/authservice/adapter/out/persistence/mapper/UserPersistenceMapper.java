package pe.nom.charlygastelo.app.authservice.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.authservice.adapter.out.persistence.document.UserDocument;
import pe.nom.charlygastelo.app.authservice.domain.model.User;

@Component
public class UserPersistenceMapper {
    public UserDocument toDocument(User domain) {
        UserDocument document = new UserDocument();
        document.setId(domain.id());
        document.setUsername(domain.username());
        document.setPasswordHash(domain.passwordHash());
        document.setRole(domain.role());
        document.setCustomerId(domain.customerId());
        return document;
    }

    public User toDomain(UserDocument document) {
        return new User(
                document.getId(),
                document.getUsername(),
                document.getPasswordHash(),
                document.getRole(),
                document.getCustomerId()
        );
    }
}

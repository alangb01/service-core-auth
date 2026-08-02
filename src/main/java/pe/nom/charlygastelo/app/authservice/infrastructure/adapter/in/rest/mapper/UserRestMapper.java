package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.UserUpdateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.UserResponse;

@Component
public class UserRestMapper {
    public User toUser(UserUpdateRequest request, String id) {
        return new User(
                id,
                request.username(),
                request.password(),
                request.role(),
                request.customerId()
        );
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.id(), user.username(), user.roles(), user.customerId());
    }
}

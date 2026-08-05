package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.application.usecase.user.*;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.UserCreateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.request.UserUpdateRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.dto.response.UserResponse;
import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final ListUsersUseCase listUsersUseCase;
    private final GetUserUseCase getUserUseCase;
    private final UserRestMapper mapper;

    @PostMapping()
    public Mono<ResponseEntity<UserResponse>> create(@RequestBody UserCreateRequest request) {
        return createUserUseCase.execute(request.username(), request.password(), request.customerId())
                    .map(u -> new UserResponse(u.id(), u.username(), u.roles(), u.customerId()))
                    .map(ResponseEntity::ok);
    }

    @PutMapping("{id}")
    public Mono<UserResponse> update(@PathVariable String id, @RequestBody UserUpdateRequest request) {
        User updateUser = mapper.toUser(request, id);
        return updateUserUseCase.execute(id, updateUser)
                .map(u -> new UserResponse(u.id(), u.username(), u.roles(), u.customerId()));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable String id) {
        return deleteUserUseCase.execute(id).map(v -> ResponseEntity.status(204).build());

    }

    @GetMapping()
    public Flux<UserResponse> findAll() {

        return listUsersUseCase.findAll()
                .map(mapper::toResponse);
    }

    @GetMapping("/{id}")
    public Mono<UserResponse> get(@PathVariable String id) {
        return getUserUseCase.getUserById(id)
                .map(mapper::toResponse);
    }
}

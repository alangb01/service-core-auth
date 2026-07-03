package pe.nom.charlygastelo.app.authservice.security;

import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    public Mono<UserPrincipal> validate(String token) {
        return Mono.fromCallable(() -> {

            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String customerId = claims.getSubject();
            String userId = claims.get("userId", String.class); // ✔ tu token usa "userId")
            List<String> roles = claims.get("roles", List.class); // ✔ tu token usa "roles"

            return new UserPrincipal(userId, customerId, roles);

        });
    }
}

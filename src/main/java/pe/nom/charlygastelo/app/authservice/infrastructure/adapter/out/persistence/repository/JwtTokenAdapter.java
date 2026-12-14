package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.model.TokenData;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;


@Slf4j
public class JwtTokenAdapter implements TokenRepositoryPort {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private final long expirationMillis;

    public JwtTokenAdapter(String secret, long expirationMillis) {
        this.secret = secret;
        this.expirationMillis = expirationMillis;
    }

    @Override
    public String generateAccessToken(User user) {

        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .subject(user.customerId())
                .claim("roles", user.roles())
                .claim("userId", user.id())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationMillis))
                .signWith(key)
                .compact();

    }


    @Override
    public boolean isValid(String token) {

        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token); // valida firma y expiración
            return true;
        }
        catch (Exception e) {
            log.info(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public long getExpirationTime() {
        return expirationMillis;
    }

    @Override
    public TokenData readToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

            Claims claims = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();


            return new TokenData(
                    claims.getSubject(),
                    claims.get("userId", String.class),
                    claims.get("roles", List.class)
            );

        } catch (Exception e) {
            return null; // token inválido
        }
    }

    @Override
    public String generateInternalToken(String serviceName) {
        Instant now = Instant.now();
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .issuer("auth-service")
                .audience().add("internal").and()
                .claim("role", "INTERNAL_SERVICE")
                .claim("service", serviceName)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(Duration.ofMinutes(30))))
                .signWith(key, Jwts.SIG.HS256)
                .compact();

    }
}
package pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;



public class JwtTokenRepository implements JwtTokenRepositoryPort {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private final long expirationMillis;

    public JwtTokenRepository(String secret, long expirationMillis) {
        this.secret = secret;
        this.expirationMillis = expirationMillis;
    }

    @Override
    public String generateAccessToken(User user) {

        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(user.customerId())
                .claim("roles", user.roles())
                .claim("userId", user.id())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }


    @Override
    public boolean isValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secret.getBytes())
                    .build()
                    .parseClaimsJws(token); // valida firma y expiración
            return true;
        }
        catch (Exception e) {
            return false;
        }
    }

    @Override
    public long getExpirationTime() {
        return expirationMillis;
    }

}
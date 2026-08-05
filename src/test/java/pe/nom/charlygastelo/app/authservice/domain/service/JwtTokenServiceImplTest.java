package pe.nom.charlygastelo.app.authservice.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import pe.nom.charlygastelo.app.authservice.infrastructure.adapter.out.persistence.repository.JwtTokenAdapter;
import pe.nom.charlygastelo.app.authservice.domain.model.User;

import java.util.List;

class JwtTokenServiceImplTest {

    private static final String SECRET = "this-is-a-very-secure-secret-key-for-hs256-tests";

//    @Test
//    void shouldGenerateValidAccessToken() {
//        JwtTokenAdapter tokenService = new JwtTokenAdapter(SECRET, 60_000);
//        User user = new User("1", "charly", "hash", List.of("USER"),"customerId");
//
//        String token = tokenService.generateAccessToken(user);
//
//        assertThat(token).isNotBlank();
//        assertThat(tokenService.isValid(token)).isTrue();
//    }
//
//    @Test
//    void shouldReturnFalseWhenTokenIsInvalid() {
//        JwtTokenAdapter tokenService = new JwtTokenAdapter(SECRET, 60_000);
//
//        boolean valid = tokenService.isValid("invalid-token");
//
//        assertThat(valid).isFalse();
//    }
//
//    @Test
//    void shouldReturnFalseWhenTokenIsExpired() throws InterruptedException {
//        JwtTokenAdapter tokenService = new JwtTokenAdapter(SECRET, 1);
//        User user = new User("1", "charly", "hash", List.of("USER"),"customerId");
//
//        String token = tokenService.generateAccessToken(user);
//
//        Thread.sleep(10);
//
//        assertThat(tokenService.isValid(token)).isFalse();
//    }
}
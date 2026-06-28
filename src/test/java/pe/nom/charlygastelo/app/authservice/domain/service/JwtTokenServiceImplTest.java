package pe.nom.charlygastelo.app.authservice.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import pe.nom.charlygastelo.app.authservice.domain.model.User;

class JwtTokenServiceImplTest {

    private static final String SECRET = "this-is-a-very-secure-secret-key-for-hs256-tests";

    @Test
    void shouldGenerateValidAccessToken() {
        JwtTokenServiceImpl tokenService = new JwtTokenServiceImpl(SECRET, 60_000);
        User user = new User("1", "charly", "hash", "USER");

        String token = tokenService.generateAccessToken(user);

        assertThat(token).isNotBlank();
        assertThat(tokenService.isValid(token)).isTrue();
    }

    @Test
    void shouldReturnFalseWhenTokenIsInvalid() {
        JwtTokenServiceImpl tokenService = new JwtTokenServiceImpl(SECRET, 60_000);

        boolean valid = tokenService.isValid("invalid-token");

        assertThat(valid).isFalse();
    }

    @Test
    void shouldReturnFalseWhenTokenIsExpired() throws InterruptedException {
        JwtTokenServiceImpl tokenService = new JwtTokenServiceImpl(SECRET, 1);
        User user = new User("1", "charly", "hash", "USER");

        String token = tokenService.generateAccessToken(user);

        Thread.sleep(10);

        assertThat(tokenService.isValid(token)).isFalse();
    }
}
package sn.supdeco.academieapi.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import sn.supdeco.academieapi.config.SecurityProperties;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private JwtEncoder jwtEncoder;

    private AuthService service;

    @BeforeEach
    void setUp() {
        SecurityProperties properties = new SecurityProperties(
                new SecurityProperties.Admin("admin", "correct-password"),
                "test-only-signing-key-with-at-least-32-bytes");
        service = new AuthService(properties, jwtEncoder);
    }

    @Test
    void refuseUnMotDePasseIncorrect() {
        assertThrows(BadCredentialsException.class,
                () -> service.login("admin", "incorrect-password"));
        verifyNoInteractions(jwtEncoder);
    }

    @Test
    void refuseUnNomUtilisateurInconnu() {
        assertThrows(BadCredentialsException.class,
                () -> service.login("unknown", "correct-password"));
        verifyNoInteractions(jwtEncoder);
    }
}

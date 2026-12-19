package sn.supdeco.academieapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record SecurityProperties(Admin admin, String jwtSecret) {
    public record Admin(String username, String password) {
    }
}

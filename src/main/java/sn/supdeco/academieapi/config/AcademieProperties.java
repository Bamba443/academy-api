package sn.supdeco.academieapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.academie")
public record AcademieProperties(String nom, String anneeUniversitaire) {
}
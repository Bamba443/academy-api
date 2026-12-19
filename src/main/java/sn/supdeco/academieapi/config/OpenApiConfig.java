package sn.supdeco.academieapi.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI academieOpenApi(AcademieProperties props) {
        return new OpenAPI().info(new Info()
                .title(props.nom())
                .version("1.0")
                .description("API de gestion académique de Supdeco"));
    }
}

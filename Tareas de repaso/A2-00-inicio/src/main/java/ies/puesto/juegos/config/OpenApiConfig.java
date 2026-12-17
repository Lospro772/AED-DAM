package ies.puesto.juegos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI pixelPlayOpenApi() {
        return new OpenAPI().info(new Info().title("PIXEL PLAY · API REST").version("4.0"));
    }
}

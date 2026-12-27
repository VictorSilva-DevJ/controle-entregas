package br.com.victor.controle_entregas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Controle de Entregas e Ganhos")
                        .version("1.0")
                        .description("API REST para registro de entregas na 99 Food, controle de despesas e cálculo de lucro líquido e ganho por km."));
    }
}
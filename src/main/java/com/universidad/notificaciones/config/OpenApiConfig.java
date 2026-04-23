package com.universidad.notificaciones.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Notificaciones Universitarias")
                        .version("1.0.0")
                        .description("""
                                API REST para gestión y envío de notificaciones universitarias.

                                Canales disponibles: EMAIL, SMS, APP_MOVIL

                                Tipos de notificación:
                                - PUBLICACION_CALIFICACIONES
                                - RECORDATORIO_PAGO_MATRICULA
                                - AVISO_CANCELACION_CLASE
                                - CONFIRMACION_INSCRIPCION_EVENTO
                                """));
    }
}

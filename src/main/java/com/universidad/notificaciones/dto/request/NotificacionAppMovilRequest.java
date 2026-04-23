package com.universidad.notificaciones.dto.request;

import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificacionAppMovilRequest {

    @NotBlank(message = "El código es obligatorio")
    private String codigo;

    @NotBlank(message = "El destinatario es obligatorio")
    private String destinatario;

    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;

    @NotNull(message = "El tipo de notificación es obligatorio")
    private TipoNotificacion tipoNotificacion;

    @NotBlank(message = "El token del dispositivo es obligatorio")
    private String tokenDispositivo;

    @NotBlank(message = "La plataforma es obligatoria")
    @Pattern(regexp = "^(iOS|Android)$", message = "La plataforma debe ser 'iOS' o 'Android'")
    private String plataforma;

    @NotBlank(message = "El título de la notificación es obligatorio")
    private String tituloNotificacion;
}

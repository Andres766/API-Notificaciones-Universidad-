package com.universidad.notificaciones.dto.request;

import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificacionEmailRequest {

    @NotBlank(message = "El código es obligatorio")
    private String codigo;

    @NotBlank(message = "El destinatario es obligatorio")
    private String destinatario;

    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;

    @NotNull(message = "El tipo de notificación es obligatorio")
    private TipoNotificacion tipoNotificacion;

    @Email(message = "El email del destinatario no es válido")
    @NotBlank(message = "El email del destinatario es obligatorio")
    private String emailDestinatario;

    @NotBlank(message = "El asunto es obligatorio")
    private String asunto;

    private String ccDestinatarios;
}

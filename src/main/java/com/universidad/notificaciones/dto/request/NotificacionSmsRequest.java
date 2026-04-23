package com.universidad.notificaciones.dto.request;

import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificacionSmsRequest {

    @NotBlank(message = "El código es obligatorio")
    private String codigo;

    @NotBlank(message = "El destinatario es obligatorio")
    private String destinatario;

    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;

    @NotNull(message = "El tipo de notificación es obligatorio")
    private TipoNotificacion tipoNotificacion;

    @NotBlank(message = "El número de teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{7,15}$", message = "El número de teléfono debe contener entre 7 y 15 dígitos")
    private String numeroTelefono;

    @NotBlank(message = "El código de país es obligatorio")
    @Pattern(regexp = "^\\+[0-9]{1,3}$", message = "El código de país debe tener formato +XX o +XXX")
    private String codigoPais;
}

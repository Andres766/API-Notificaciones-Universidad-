package com.universidad.notificaciones.dto.response;

import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class NotificacionResponse {

    // Campos comunes
    private Long id;
    private String codigo;
    private String destinatario;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private EstadoNotificacion estado;
    private TipoNotificacion tipoNotificacion;
    private CanalNotificacion canal;

    // Campos específicos de Email (null si canal != EMAIL)
    private String emailDestinatario;
    private String asunto;
    private String ccDestinatarios;

    // Campos específicos de SMS (null si canal != SMS)
    private String numeroTelefono;
    private String codigoPais;

    // Campos específicos de App Móvil (null si canal != APP_MOVIL)
    private String tokenDispositivo;
    private String plataforma;
    private String tituloNotificacion;
}

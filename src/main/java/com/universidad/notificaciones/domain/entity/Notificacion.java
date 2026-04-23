package com.universidad.notificaciones.domain.entity;

import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Entidad base para todas las notificaciones.
 * Usa herencia JOINED: tabla base + tabla específica por canal.
 * El discriminador "canal" identifica el tipo concreto en BD.
 */
@Entity
@Table(name = "notificaciones")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "canal", discriminatorType = DiscriminatorType.STRING, length = 20)
@Getter
@Setter
@NoArgsConstructor
public abstract class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    @Column(nullable = false, length = 200)
    private String destinatario;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoNotificacion estado;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_notificacion", nullable = false, length = 50)
    private TipoNotificacion tipoNotificacion;

    // Permite leer el discriminador como enum sin duplicar columna en BD
    @Column(name = "canal", insertable = false, updatable = false)
    private String canalDiscriminator;

    public CanalNotificacion getCanal() {
        if (this instanceof NotificacionEmail) return CanalNotificacion.EMAIL;
        if (this instanceof NotificacionSms) return CanalNotificacion.SMS;
        if (this instanceof NotificacionAppMovil) return CanalNotificacion.APP_MOVIL;
        
        if (canalDiscriminator == null) {
            return null;
        }
        return CanalNotificacion.valueOf(canalDiscriminator);
    }
}

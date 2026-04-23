package com.universidad.notificaciones.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notificaciones_app_movil")
@DiscriminatorValue("APP_MOVIL")
@PrimaryKeyJoinColumn(name = "notificacion_id")
@Getter
@Setter
@NoArgsConstructor
public class NotificacionAppMovil extends Notificacion {

    @Column(name = "token_dispositivo", nullable = false, length = 500)
    private String tokenDispositivo;

    @Column(nullable = false, length = 10)
    private String plataforma;

    @Column(name = "titulo_notificacion", nullable = false, length = 200)
    private String tituloNotificacion;
}

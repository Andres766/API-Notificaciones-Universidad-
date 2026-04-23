package com.universidad.notificaciones.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notificaciones_sms")
@DiscriminatorValue("SMS")
@PrimaryKeyJoinColumn(name = "notificacion_id")
@Getter
@Setter
@NoArgsConstructor
public class NotificacionSms extends Notificacion {

    @Column(name = "numero_telefono", nullable = false, length = 20)
    private String numeroTelefono;

    @Column(name = "codigo_pais", nullable = false, length = 5)
    private String codigoPais;
}

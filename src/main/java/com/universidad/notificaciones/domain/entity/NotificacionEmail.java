package com.universidad.notificaciones.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notificaciones_email")
@DiscriminatorValue("EMAIL")
@PrimaryKeyJoinColumn(name = "notificacion_id")
@Getter
@Setter
@NoArgsConstructor
public class NotificacionEmail extends Notificacion {

    @Column(name = "email_destinatario", nullable = false, length = 200)
    private String emailDestinatario;

    @Column(nullable = false, length = 300)
    private String asunto;

    @Column(name = "cc_destinatarios", length = 500)
    private String ccDestinatarios;
}

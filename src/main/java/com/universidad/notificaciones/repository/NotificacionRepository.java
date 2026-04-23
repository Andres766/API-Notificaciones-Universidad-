package com.universidad.notificaciones.repository;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {

    Optional<Notificacion> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    List<Notificacion> findByEstado(EstadoNotificacion estado);

    List<Notificacion> findByTipoNotificacion(TipoNotificacion tipo);

    List<Notificacion> findByCanalDiscriminator(String canal);
}

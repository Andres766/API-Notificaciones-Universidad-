package com.universidad.notificaciones.controller;

import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import com.universidad.notificaciones.dto.request.NotificacionAppMovilRequest;
import com.universidad.notificaciones.dto.request.NotificacionEmailRequest;
import com.universidad.notificaciones.dto.request.NotificacionSmsRequest;
import com.universidad.notificaciones.dto.response.NotificacionResponse;
import com.universidad.notificaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notificaciones")
@RequiredArgsConstructor
@Tag(name = "Notificaciones", description = "API para gestión y envío de notificaciones universitarias")
public class NotificacionController {

    private final NotificacionService service;

    // ─── Endpoints de envío ────────────────────────────────────────────────────

    @PostMapping("/email")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Enviar notificación por correo electrónico")
    public ResponseEntity<NotificacionResponse> enviarEmail(
            @Valid @RequestBody NotificacionEmailRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.enviarEmail(request));
    }

    @PostMapping("/sms")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Enviar notificación por mensaje de texto (SMS)")
    public ResponseEntity<NotificacionResponse> enviarSms(
            @Valid @RequestBody NotificacionSmsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.enviarSms(request));
    }

    @PostMapping("/app-movil")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Enviar notificación push a aplicación móvil")
    public ResponseEntity<NotificacionResponse> enviarAppMovil(
            @Valid @RequestBody NotificacionAppMovilRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.enviarAppMovil(request));
    }

    // ─── Endpoints de consulta ─────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Listar todas las notificaciones")
    public ResponseEntity<List<NotificacionResponse>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar notificación por ID")
    public ResponseEntity<NotificacionResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/codigo/{codigo}")
    @Operation(summary = "Buscar notificación por código único")
    public ResponseEntity<NotificacionResponse> buscarPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(service.buscarPorCodigo(codigo));
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar notificaciones por estado (PENDIENTE, ENVIADA, FALLIDA)")
    public ResponseEntity<List<NotificacionResponse>> listarPorEstado(
            @PathVariable EstadoNotificacion estado) {
        return ResponseEntity.ok(service.listarPorEstado(estado));
    }

    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Listar notificaciones por tipo de situación universitaria")
    public ResponseEntity<List<NotificacionResponse>> listarPorTipo(
            @PathVariable TipoNotificacion tipo) {
        return ResponseEntity.ok(service.listarPorTipo(tipo));
    }

    @GetMapping("/canal/{canal}")
    @Operation(summary = "Listar notificaciones por canal (EMAIL, SMS, APP_MOVIL)")
    public ResponseEntity<List<NotificacionResponse>> listarPorCanal(
            @PathVariable CanalNotificacion canal) {
        return ResponseEntity.ok(service.listarPorCanal(canal));
    }

    // ─── Endpoints de gestión ──────────────────────────────────────────────────

    @PostMapping("/{id}/reenviar")
    @Operation(summary = "Reenviar una notificación existente")
    public ResponseEntity<NotificacionResponse> reenviar(@PathVariable Long id) {
        return ResponseEntity.ok(service.reenviar(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar una notificación")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

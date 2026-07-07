package com.upiiz.ETS.controllers;

import com.upiiz.ETS.dtos.CitaRequest;
import com.upiiz.ETS.models.Cita;
import com.upiiz.ETS.services.CitaService;
import com.upiiz.ETS.services.MascotaService;
import com.upiiz.ETS.services.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas", description = "CRUD REST de citas")
@SecurityRequirement(name = "bearerAuth")
public class ApiCitasController {
    //Este controlador se usa para Angular y Swagger
    private final CitaService citaService;
    private final MascotaService mascotaService;
    private final VeterinarioService veterinarioService;

    public ApiCitasController(CitaService citaService, MascotaService mascotaService, VeterinarioService veterinarioService) {
        this.citaService = citaService;
        this.mascotaService = mascotaService;
        this.veterinarioService = veterinarioService;
    }

    //Mostrar el listado de citas en formato JSON
    @GetMapping
    @Operation(summary = "Listar citas")
    public ResponseEntity<List<Cita>> citas() {
        return ResponseEntity.ok(citaService.findAll());
    }

    //Buscar una cita por su id
    @GetMapping("/{id}")
    @Operation(summary = "Buscar cita por ID")
    public ResponseEntity<Cita> citaPorId(@PathVariable int id) {
        Cita cita = citaService.getCita(id);
        if (cita == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cita);
    }

    //Guardar una cita desde Angular o Swagger
    @PostMapping
    @Operation(summary = "Crear cita")
    public ResponseEntity<Cita> nuevaCitaAgregar(@Valid @RequestBody CitaRequest request) {
        if (mascotaService.getMascota(request.getMascotaId()) == null || veterinarioService.getVeterinario(request.getVeterinarioId()) == null) {
            return ResponseEntity.badRequest().build();
        }

        Cita cita = new Cita(0, request.getMascotaId(), request.getVeterinarioId(), request.getFecha(), request.getHora(), request.getMotivo());
        Cita citaGuardada = citaService.saveApi(cita);
        return ResponseEntity.status(HttpStatus.CREATED).body(citaGuardada);
    }

    //Actualizar una cita desde Angular o Swagger
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cita")
    public ResponseEntity<Cita> actualizarCita(@PathVariable int id, @Valid @RequestBody CitaRequest request) {
        if (mascotaService.getMascota(request.getMascotaId()) == null || veterinarioService.getVeterinario(request.getVeterinarioId()) == null) {
            return ResponseEntity.badRequest().build();
        }

        Cita cita = new Cita(id, request.getMascotaId(), request.getVeterinarioId(), request.getFecha(), request.getHora(), request.getMotivo());
        Cita citaActualizada = citaService.updateApi(cita);
        if (citaActualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(citaActualizada);
    }

    //Eliminar una cita desde Angular o Swagger
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cita")
    public ResponseEntity<Void> eliminarCita(@PathVariable int id) {
        boolean eliminado = citaService.deleteApi(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

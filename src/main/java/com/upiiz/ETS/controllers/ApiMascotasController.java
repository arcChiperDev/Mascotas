package com.upiiz.ETS.controllers;

import com.upiiz.ETS.dtos.MascotaRequest;
import com.upiiz.ETS.models.Mascota;
import com.upiiz.ETS.services.MascotaService;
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
@RequestMapping("/api/mascotas")
@Tag(name = "Mascotas", description = "CRUD REST de mascotas")
@SecurityRequirement(name = "bearerAuth")
public class ApiMascotasController {
    //Este controlador se usa para Angular y Swagger
    private final MascotaService mascotaService;

    public ApiMascotasController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    //Mostrar el listado de mascotas en formato JSON
    @GetMapping
    @Operation(summary = "Listar mascotas")
    public ResponseEntity<List<Mascota>> mascotas() {
        return ResponseEntity.ok(mascotaService.findAll());
    }

    //Buscar una mascota por su id
    @GetMapping("/{id}")
    @Operation(summary = "Buscar mascota por ID")
    public ResponseEntity<Mascota> mascotaPorId(@PathVariable int id) {
        Mascota mascota = mascotaService.getMascota(id);
        if (mascota == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mascota);
    }

    //Guardar una mascota desde Angular o Swagger
    @PostMapping
    @Operation(summary = "Crear mascota")
    public ResponseEntity<Mascota> nuevaMascotaAgregar(@Valid @RequestBody MascotaRequest request) {
        Mascota mascota = new Mascota(0, request.getNombre(), request.getEdad(), request.getObservaciones());
        Mascota mascotaGuardada = mascotaService.saveApi(mascota);
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaGuardada);
    }

    //Actualizar una mascota desde Angular o Swagger
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar mascota")
    public ResponseEntity<Mascota> actualizarMascota(@PathVariable int id, @Valid @RequestBody MascotaRequest request) {
        Mascota mascota = new Mascota(id, request.getNombre(), request.getEdad(), request.getObservaciones());
        Mascota mascotaActualizada = mascotaService.updateApi(mascota);
        if (mascotaActualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mascotaActualizada);
    }

    //Eliminar una mascota desde Angular o Swagger
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar mascota")
    public ResponseEntity<Void> eliminarMascota(@PathVariable int id) {
        boolean eliminado = mascotaService.deleteApi(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

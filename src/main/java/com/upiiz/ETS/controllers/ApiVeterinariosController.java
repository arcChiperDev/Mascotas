package com.upiiz.ETS.controllers;

import com.upiiz.ETS.dtos.VeterinarioRequest;
import com.upiiz.ETS.models.Veterinario;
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
@RequestMapping("/api/veterinarios")
@Tag(name = "Veterinarios", description = "CRUD REST de veterinarios")
@SecurityRequirement(name = "bearerAuth")
public class ApiVeterinariosController {
    //Este controlador se usa para Angular y Swagger
    private final VeterinarioService veterinarioService;

    public ApiVeterinariosController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    //Mostrar el listado de veterinarios en formato JSON
    @GetMapping
    @Operation(summary = "Listar veterinarios")
    public ResponseEntity<List<Veterinario>> veterinarios() {
        return ResponseEntity.ok(veterinarioService.findAll());
    }

    //Buscar un veterinario por su id
    @GetMapping("/{id}")
    @Operation(summary = "Buscar veterinario por ID")
    public ResponseEntity<Veterinario> veterinarioPorId(@PathVariable int id) {
        Veterinario veterinario = veterinarioService.getVeterinario(id);
        if (veterinario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(veterinario);
    }

    //Guardar un veterinario desde Angular o Swagger
    @PostMapping
    @Operation(summary = "Crear veterinario")
    public ResponseEntity<Veterinario> nuevoVeterinarioAgregar(@Valid @RequestBody VeterinarioRequest request) {
        Veterinario veterinario = new Veterinario(0, request.getNombre(), request.getEspecialidad(), request.getTelefono(), request.getCorreo());
        Veterinario veterinarioGuardado = veterinarioService.saveApi(veterinario);
        return ResponseEntity.status(HttpStatus.CREATED).body(veterinarioGuardado);
    }

    //Actualizar un veterinario desde Angular o Swagger
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar veterinario")
    public ResponseEntity<Veterinario> actualizarVeterinario(@PathVariable int id, @Valid @RequestBody VeterinarioRequest request) {
        Veterinario veterinario = new Veterinario(id, request.getNombre(), request.getEspecialidad(), request.getTelefono(), request.getCorreo());
        Veterinario veterinarioActualizado = veterinarioService.updateApi(veterinario);
        if (veterinarioActualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(veterinarioActualizado);
    }

    //Eliminar un veterinario desde Angular o Swagger
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar veterinario")
    public ResponseEntity<Void> eliminarVeterinario(@PathVariable int id) {
        boolean eliminado = veterinarioService.deleteApi(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

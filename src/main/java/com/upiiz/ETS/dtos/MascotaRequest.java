package com.upiiz.ETS.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class MascotaRequest {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80, message = "El nombre no debe superar 80 caracteres")
    private String nombre;

    @Min(value = 0, message = "La edad no puede ser negativa")
    private int edad;

    @Size(max = 250, message = "Las observaciones no deben superar 250 caracteres")
    private String observaciones;

    public MascotaRequest() {
    }

    public MascotaRequest(String nombre, int edad, String observaciones) {
        this.nombre = nombre;
        this.edad = edad;
        this.observaciones = observaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

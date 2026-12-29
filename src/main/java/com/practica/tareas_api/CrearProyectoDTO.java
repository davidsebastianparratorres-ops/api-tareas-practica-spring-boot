package com.practica.tareas_api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearProyectoDTO(
    @NotBlank(message = "El nombre del proyecto es obligatorio")
    @Size(min = 3, max = 80, message = "El nombre debe tener entre 3 y 80 caracteres")
    String nombre
) {}

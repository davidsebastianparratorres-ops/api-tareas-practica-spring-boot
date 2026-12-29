package com.practica.tareas_api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearTareaDTO(
    @NotBlank(message = "El título de la tarea es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    String titulo,

    @NotNull(message = "El ID del proyecto es obligatorio")
    Long proyectoId
) {}

package com.practica.tareas_api;

public record Tarea(
    Long id,
    String titulo,
    boolean completada
) {}

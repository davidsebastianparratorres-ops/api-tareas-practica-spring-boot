package com.practica.tareas_api;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByCompletada(boolean completada);

    List<Tarea> findByProyectoId(Long proyectoId);
}

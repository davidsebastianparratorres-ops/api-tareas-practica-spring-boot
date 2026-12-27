package com.practica.tareas_api;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final List<Tarea> tareas = new ArrayList<>();
    private long contadorId = 1;

    // 1. Listar todas (GET /api/tareas)
    @GetMapping
    public List<Tarea> listarTareas() {
        return tareas;
    }

    // 2. Buscar una por ID (GET /api/tareas/1)
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        for (Tarea t : tareas) {
            if (t.id().equals(id)) {
                return ResponseEntity.ok(t); // 200 OK
            }
        }
        return ResponseEntity.notFound().build(); // 404 Not Found
    }

    // 3. Crear una nueva (POST /api/tareas)
    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea nuevaTarea) {
        Tarea tareaGuardada = new Tarea(contadorId++, nuevaTarea.titulo(), false);
        tareas.add(tareaGuardada);
        return tareaGuardada;
    }

    // 4. Marcar como completada (PATCH /api/tareas/1/completar)
    @PatchMapping("/{id}/completar")
    public ResponseEntity<Tarea> completarTarea(@PathVariable Long id) {
        for (int i = 0; i < tareas.size(); i++) {
            Tarea actual = tareas.get(i);
            if (actual.id().equals(id)) {
                // Como 'record' es inmutable, creamos una copia con completada = true
                Tarea actualizada = new Tarea(actual.id(), actual.titulo(), true);
                tareas.set(i, actualizada);
                return ResponseEntity.ok(actualizada);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // 5. Eliminar una tarea (DELETE /api/tareas/1)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        boolean eliminada = tareas.removeIf(t -> t.id().equals(id));
        if (eliminada) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.notFound().build(); // 404 Not Found
    }
}

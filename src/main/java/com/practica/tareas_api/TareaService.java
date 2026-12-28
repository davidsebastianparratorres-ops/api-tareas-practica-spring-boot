package com.practica.tareas_api;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;
     // Spring inyecta el repositorio automáticamente
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    // Optional es una caja de Java que puede traer una Tarea o venir vacía
    public Optional<Tarea> buscarPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea crear(CrearTareaDTO dto) {
        Tarea nueva = new Tarea(dto.titulo(), false);
        return tareaRepository.save(nueva); // Hace INSERT en SQL
    }

    public Optional<Tarea> marcarComoCompletada(Long id) {
        Optional<Tarea> encontrada = tareaRepository.findById(id);
        encontrada.ifPresent(tarea -> {
            tarea.setCompletada(true);
            tareaRepository.save(tarea); // Hace UPDATE en SQL
        });
        return encontrada;
    }

    public boolean eliminar(Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id); // Hace DELETE en SQL
            return true;
        }
        return false;
    }
}

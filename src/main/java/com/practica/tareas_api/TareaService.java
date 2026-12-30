package com.practica.tareas_api;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;
    private final ProyectoRepository proyectoRepository;
    // Spring inyecta ambos repositorios automáticamente
    public TareaService(TareaRepository tareaRepository, ProyectoRepository proyectoRepository) {
        this.tareaRepository = tareaRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    public List<Tarea> listarConFiltros(Long proyectoId, Boolean completada) {
        if (proyectoId != null) {
            return tareaRepository.findByProyectoId(proyectoId);
        }
        if (completada != null) {
            return tareaRepository.findByCompletada(completada);
        }
        return tareaRepository.findAll();
    }

    // Optional es una caja de Java que puede traer una Tarea o venir vacía
    public Optional<Tarea> buscarPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea crear(CrearTareaDTO dto) {
        Proyecto proyecto = proyectoRepository.findById(dto.proyectoId())
                .orElseThrow(() -> new IllegalArgumentException("No existe un proyecto con el ID: " + dto.proyectoId()));

        Tarea nueva = new Tarea(dto.titulo(), false, proyecto);
        return tareaRepository.save(nueva);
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

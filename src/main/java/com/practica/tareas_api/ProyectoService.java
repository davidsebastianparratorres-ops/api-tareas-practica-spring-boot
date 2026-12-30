package com.practica.tareas_api;


import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    public List<Proyecto> listarTodos() {
        return proyectoRepository.findAll();
    }

    public Proyecto crear(CrearProyectoDTO dto) {
        Proyecto nuevo = new Proyecto(dto.nombre());
        return proyectoRepository.save(nuevo);
    }
}

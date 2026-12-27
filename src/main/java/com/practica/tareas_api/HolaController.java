package com.practica.tareas_api;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping("/hola")
    public Map<String, String> saludar() {
        return Map.of(
            "mensaje", "Mi primer backend en Spring Boot funciona",
            "estado", "ok"
        );
    }
}

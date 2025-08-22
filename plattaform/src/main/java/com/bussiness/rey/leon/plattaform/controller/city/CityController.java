package com.bussiness.rey.leon.plattaform.controller.city;

import com.bussiness.rey.leon.plattaform.model.city.City;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/city")
public class CityController {

    // Obtener todos
    @GetMapping
    public ResponseEntity<List<City>> getAll() {
        // TODO: Implementar lógica para obtener todos los registros
        return ResponseEntity.ok().body(null);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<City> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        return ResponseEntity.ok().body(null);
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<City> create(@RequestBody City request) {
        // TODO: Implementar lógica para crear
        return ResponseEntity.ok().body(null);
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<City> update(@PathVariable Long id, @RequestBody City request) {
        // TODO: Implementar lógica para actualizar
        return ResponseEntity.ok().body(null);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        return ResponseEntity.noContent().build();
    }
}
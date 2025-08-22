package com.bussiness.rey.leon.plattaform.controller.departament;

import com.bussiness.rey.leon.plattaform.model.departament.Department;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    // Obtener todos
    @GetMapping
    public ResponseEntity<List<Department>> getAll() {
        // TODO: Implementar lógica para obtener todos los registros
        return ResponseEntity.ok().body(null);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        return ResponseEntity.ok().body(null);
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<Department> create(@RequestBody Department request) {
        // TODO: Implementar lógica para crear
        return ResponseEntity.ok().body(null);
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department request) {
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
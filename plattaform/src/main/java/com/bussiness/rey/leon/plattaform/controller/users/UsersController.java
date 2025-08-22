package com.bussiness.rey.leon.plattaform.controller.users;

import com.bussiness.rey.leon.plattaform.dto.users.UserRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.users.UserService;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UsersController {

    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }


    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<User>>> getAll(Pageable pageable,
                                              @RequestParam(required = false) String search) {
        // TODO: Implementar lógica para obtener todos los registros
        try {
            Page<User> items = this.userService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "List retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error retrieving list: " + e.getMessage(), null));
        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        try {
            User item = this.userService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item found", item));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error: item not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<User>> create(@RequestBody UserRequest request) {
        // TODO: Implementar lógica para crear
        try {
            User created = this.userService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Item created successfully", created));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @GetMapping("/debug")
    public ResponseEntity<?> debug(Authentication auth) {
        return ResponseEntity.ok(auth.getAuthorities());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> update(@PathVariable Long id, @RequestBody UserRequest request) {
        // TODO: Implementar lógica para actualizar
        try {
            User updated = this.userService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item updated successfully", updated));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error updating item: " + e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        try {
            this.userService.delete(id);
            Map<String, Long> deleted = new HashMap<>();
            deleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item deleted successfully", deleted));
        } catch (Exception e) {
            Map<String, Long> error = new HashMap<>();
            error.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error deleting item: " + e.getMessage(), error));
        }
    }

    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleUnrecognizedField(UnrecognizedPropertyException ex) {
        return ResponseEntity
                .badRequest()
                .body("Campo no permitido en el JSON: " + ex.getPropertyName());
    }
}
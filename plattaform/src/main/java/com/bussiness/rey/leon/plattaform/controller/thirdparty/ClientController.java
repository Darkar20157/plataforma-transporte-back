package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ClientService;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ClientListResponse>>> getAll(Pageable pageable,
                                                            @RequestParam(required = false) String search
    ) {
        try {
            Page<ClientListResponse> items = this.clientService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "List retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error retrieving list: " + e.getMessage(), null));
        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Client>> getById(@PathVariable Long id) {
        try {
            Client item = this.clientService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item found", item));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error: item not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Client>> create(@Valid @RequestBody ClientRequest request) {
        try {
            Client created = this.clientService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Item created successfully", created));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Client>> update(@PathVariable Long id, @Valid @RequestBody ClientRequest request) {
        try {
            Client updated = this.clientService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item updated successfully", updated));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error updating item: " + e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        try {
            this.clientService.delete(id);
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

    //TODO: Exception para impedir campo NO reconocidos
    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleUnrecognizedField(UnrecognizedPropertyException ex) {
        return ResponseEntity
                .badRequest()
                .body("Campo no permitido en el JSON: " + ex.getPropertyName());
    }
}
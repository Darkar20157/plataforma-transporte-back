package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ProviderService;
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
@RequestMapping("/api/provider")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProviderListResponse>>> getAll(Pageable pageable,
                                                                          @RequestParam(required = false) String search) {
        try {
            Page<ProviderListResponse> items = this.providerService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "List retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error retrieving list: " + e.getMessage(), null));
        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Provider>> getById(@PathVariable Long id) {
        try {
            Provider item = this.providerService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item found", item));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error: item not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Provider>> create(@Valid @RequestBody ProviderRequest request) {
        try {
            Provider created = this.providerService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Item created successfully", created));
        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Error creating item: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Provider>> update(@PathVariable Long id, @Valid @RequestBody ProviderRequest request) {
        try {
            Provider updated = this.providerService.update(id, request);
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
            this.providerService.delete(id);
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
    public ResponseEntity<ApiResponse> handleUnrecognizedField(UnrecognizedPropertyException ex) {
        return ResponseEntity
                .badRequest()
                .body(new ApiResponse<>(false, "Campo no permitido en el JSON: "+ ex.getPropertyName(), null));
    }
}
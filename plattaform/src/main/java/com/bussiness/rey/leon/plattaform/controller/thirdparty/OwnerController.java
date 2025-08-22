package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.OwnerService;
import com.bussiness.rey.leon.plattaform.utils.Loggable;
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
@RequestMapping("/api/owner")
public class OwnerController extends Loggable {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<OwnerListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        // TODO: Implementar lógica para obtener todos los registros
        logger.info("Listando propietarios...");
        try {
            Page<OwnerListResponse> owners = this.ownerService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "Page owners", owners));
        }catch (Exception e) {
            logger.error("Error al listar propietarios: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error getAll owners", null));

        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Owner>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando propietario por ID");
        try {
            Owner owner = this.ownerService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Owner found", owner));
        }catch (Exception e) {
            logger.error("Error al encontrar propietario por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error owner not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Owner>> create(@Valid @RequestBody OwnerRequest request) {
        // TODO: Implementar lógica para crear
        logger.info("Guardando nuevo propietario");
        try {
            Owner owner = this.ownerService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Owner created success", owner));
        }catch (Exception e) {
            logger.error("Error al guardar propietario : {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse<>(false,
                    "Error create owner: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Owner>> update(@PathVariable Long id,
                                                     @Valid @RequestBody OwnerRequest request) {
        // TODO: Implementar lógica para actualizar
        logger.info("Actualizando nuevo propietario");
        try {
            Owner owner = this.ownerService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Owner updated success", owner));
        } catch (Exception e) {
            logger.error("Error al actualizar propietario por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error update owner: "+e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        logger.error("Entra eliminar el propietario");
        try {
            this.ownerService.delete(id);
            Map<String, Long> ownerDeleted = new HashMap<>();
            ownerDeleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Owner deleted success", ownerDeleted));
        } catch (Exception e) {
            logger.error("Error al eliminar propietario por ID: {}", e.getMessage());
            Map<String, Long> errorDelete = new HashMap<>();
            errorDelete.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error delete owner", errorDelete));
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
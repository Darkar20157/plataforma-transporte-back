package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.AdministrativeService;
import com.bussiness.rey.leon.plattaform.utils.Loggable;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/administrative")
public class AdministrativeController extends Loggable {

    private final AdministrativeService administrativeService;

    public AdministrativeController(AdministrativeService administrativeService) {
        this.administrativeService = administrativeService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<AdministrativeListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        // TODO: Implementar lógica para obtener todos los registros
        logger.info("Listando administrativos...");
        try {
            Page<AdministrativeListResponse> administratives = this.administrativeService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "Page administrative", administratives));
        }catch (Exception e) {
            logger.error("Error al listar administrativos: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error getAll administrative", null));

        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Administrative>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando administrativo por ID");
        try {
            Administrative administrative = this.administrativeService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Administrativo found", administrative));
        }catch (Exception e) {
            logger.error("Error al encontrar administrativo por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error administrativo not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Administrative>> create(@RequestBody AdministrativeRequest request) {
        // TODO: Implementar lógica para crear
        logger.info("Guardando nuevo administrativo");
        try {
            Administrative administrative = this.administrativeService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Administrative created success", administrative));
        }catch (Exception e) {
            logger.error("Error al guardar administrativo : {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse<>(false,
                    "Error create administrativo: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Administrative>> update(@PathVariable Long id,
                                                              @RequestBody AdministrativeRequest request) {
        // TODO: Implementar lógica para actualizar
        logger.info("Actualizando nuevo administrativo");
        try {
            Administrative administrative = this.administrativeService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Administrative updated success", administrative));
        } catch (Exception e) {
            logger.error("Error al actualizar administrativo por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error update administrative: "+e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        logger.error("Entra eliminar el administrativo");
        try {
            this.administrativeService.delete(id);
            Map<String, Long> administriveDeleted = new HashMap<>();
            administriveDeleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Contract deleted success", administriveDeleted));
        } catch (Exception e) {
            logger.error("Error al eliminar administrativo por ID: {}", e.getMessage());
            Map<String, Long> errorDelete = new HashMap<>();
            errorDelete.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error delete administrative", errorDelete));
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
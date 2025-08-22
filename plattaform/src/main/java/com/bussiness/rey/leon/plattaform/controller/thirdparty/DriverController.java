package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.DriverService;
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
@RequestMapping("/api/driver")
public class DriverController extends Loggable {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<DriverListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        // TODO: Implementar lógica para obtener todos los registros
        logger.info("Listando drivers...");
        try {
            Page<DriverListResponse> drivers = this.driverService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "Page drivers", drivers));
        }catch (Exception e) {
            logger.error("Error al listar conductores: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error getAll conductores", null));

        }
    }
    
    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Driver>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando conductor por ID");
        try {
            Driver driver = this.driverService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Driver found", driver));
        }catch (Exception e) {
            logger.error("Error al encontrar conductor por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error driver not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Driver>> create(@Valid @RequestBody DriverRequest request) {
        // TODO: Implementar lógica para crear
        logger.info("Guardando nuevo conductor");
        try {
            Driver driver = this.driverService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Driver created success", driver));
        }catch (Exception e) {
            logger.error("Error al guardar conductor : {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse<>(false,
                    "Error create driver: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Driver>> update(@PathVariable Long id,
                                                      @RequestBody DriverRequest request) {
        // TODO: Implementar lógica para actualizar
        logger.info("Actualizando nuevo conductor");
        try {
            Driver driver = this.driverService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Driver updated success", driver));
        } catch (Exception e) {
            logger.error("Error al actualizar conductor por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error update driver: "+e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        logger.error("Entra eliminar el conductor");
        try {
            this.driverService.delete(id);
            Map<String, Long> driverDeleted = new HashMap<>();
            driverDeleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Driver deleted success", driverDeleted));
        } catch (Exception e) {
            logger.error("Error al eliminar conductor por ID: {}", e.getMessage());
            Map<String, Long> errorDelete = new HashMap<>();
            errorDelete.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error delete driver", errorDelete));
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
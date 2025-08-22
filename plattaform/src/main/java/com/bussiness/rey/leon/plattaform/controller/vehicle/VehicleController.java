package com.bussiness.rey.leon.plattaform.controller.vehicle;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleListResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleService;
import com.bussiness.rey.leon.plattaform.utils.Loggable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController extends Loggable {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<VehicleListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        // TODO: Implementar lógica para obtener todos los registros
        logger.info("Listando vehiculos...");
        try {
            Page<VehicleListResponse> vehicles = this.vehicleService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "Page vehicles", vehicles));
        }catch (Exception e) {
            logger.error("Error al listar vehiculos: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error getAll vehicles", null));
        }
    }
    
    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vehicle>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando vehiculo por ID");
        try {
            Vehicle vehicle = this.vehicleService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle found", vehicle));
        }catch (Exception e) {
            logger.error("Error al encontrar vehiculo por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error vehicle not found", null));
        }
    }

    @GetMapping("/getList")
    public ResponseEntity<ApiResponse<List<VehicleMinimalResponse>>> getAllList() {
        logger.info("Buscando vehiculo por ID");
        try {
            List<VehicleMinimalResponse> vehicle = this.vehicleService.getAllList();
            return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle found", vehicle));
        }catch (Exception e) {
            logger.error("Error al encontrar vehiculo por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error vehicle not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Vehicle>> create(@RequestBody VehicleRequest request) {
        // TODO: Implementar lógica para crear
        logger.info("Guardando nuevo vehiculo");
        try {
            Vehicle vehicle = this.vehicleService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Vehicle created success", vehicle));
        }catch (Exception e) {
            logger.error("Error al guardar vehiculo : {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse<>(false,
                    "Error create vehicle: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Vehicle>> update(@PathVariable Long id,
                                                       @RequestBody VehicleRequest request) {
        // TODO: Implementar lógica para actualizar
        logger.info("Actualizando nuevo vehiculo");
        try {
            Vehicle vehicle = this.vehicleService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle updated success", vehicle));
        } catch (Exception e) {
            logger.error("Error al actualizar vehiculo por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error update vehicle: "+e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        logger.error("Entra eliminar el vehiculo");
        try {
            this.vehicleService.delete(id);
            Map<String, Long> vehicleDeleted = new HashMap<>();
            vehicleDeleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle deleted success", vehicleDeleted));
        } catch (Exception e) {
            logger.error("Error al eliminar vehiculo por ID: {}", e.getMessage());
            Map<String, Long> errorDelete = new HashMap<>();
            errorDelete.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error delete vehicle", errorDelete));
        }
    }
}
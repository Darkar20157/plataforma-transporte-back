package com.bussiness.rey.leon.plattaform.controller.contract;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractListResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.contract.ContractService;
import com.bussiness.rey.leon.plattaform.utils.Loggable;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contract")
public class ContractController extends Loggable {

    @Autowired
    private ContractService contractService;

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ContractListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        // TODO: Implementar lógica para obtener todos los registros
        logger.info("Listando contratos...");
        try {
            Page<ContractListResponse> contracts = this.contractService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "Page contracts", contracts));
        }catch (Exception e) {
            logger.error("Error al listar contratos: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error getAll contracts", null));
        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ContractDetailResponse>> getById(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando contrato por ID");
        try {
            ContractDetailResponse contract = this.contractService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Contract found", contract));
        }catch (Exception e) {
            logger.error("Error al encontrar contrato por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error contract not found", null));
        }
    }

    @GetMapping("/getList")
    public ResponseEntity<ApiResponse<List<Contract>>> getAllList() {
        logger.info("Buscando vehiculo por ID");
        try {
            List<Contract> vehicle = this.contractService.getAllList();
            return ResponseEntity.ok(new ApiResponse<>(true, "Contract List found", vehicle));
        }catch (Exception e) {
            logger.error("Error al encontrar contract por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error contract not found", null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Contract>> create(@RequestBody @Valid ContractRequest request) {
        // TODO: Implementar lógica para crear
        logger.info("Guardando nuevo contrato");
        try {
            Contract contract = this.contractService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Contract created success", contract));
        }catch (Exception e) {
            logger.error("Error al guardar contrato : {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse<>(false,
                    "Error create contract: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Contract>> update(@PathVariable Long id,
                                    @Valid @RequestBody ContractRequest request) {
        // TODO: Implementar lógica para actualizar
        logger.info("Actualizando nuevo contrato");
        try {
            Contract contract = this.contractService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Contract updated success", contract));
        } catch (Exception e) {
            logger.error("Error al actualizar contrato por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error update contract: "+e.getMessage(), null));
        }
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> delete(@PathVariable Long id) {
        // TODO: Implementar lógica para eliminar
        logger.error("Entra eliminar el contrato");
        try {
            this.contractService.delete(id);
            Map<String, Long> contractDeleted = new HashMap<>();
            contractDeleted.put("id", id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Contract deleted success", contractDeleted));
        } catch (Exception e) {
            logger.error("Error al eliminar contrato por ID: {}", e.getMessage());
            Map<String, Long> errorDelete = new HashMap<>();
            errorDelete.put("id", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error delete contract", errorDelete));
        }
    }
}
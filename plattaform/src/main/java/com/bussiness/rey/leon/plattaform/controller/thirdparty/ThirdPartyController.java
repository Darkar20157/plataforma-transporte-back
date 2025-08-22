package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.utils.Loggable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/third-party")
public class ThirdPartyController extends Loggable {

    private final ThirdPartyService thirdPartyService;

    public ThirdPartyController(ThirdPartyService thirdPartyService) {
        this.thirdPartyService = thirdPartyService;
    }

    @GetMapping("/getByDocumentNro")
    public ResponseEntity<ApiResponse<ThirdParty>> getByDocument(
            @RequestParam String typeDocument,
            @RequestParam String documentNro) {
        // TODO: Implementar lógica para obtener por TypeDocument y DocumentNRO
        logger.info("Buscando conductor por Documento");
        try {
            ThirdParty thirdParty = this.thirdPartyService.getByDocumentNro(typeDocument, documentNro);
            return ResponseEntity.ok(new ApiResponse<>(true, "ThirdParty found", thirdParty));
        }catch (Exception e) {
            logger.error("Error al encontrar conductor por documento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error thirdPparty not found", null));
        }
    }

    @GetMapping("/getByEmail")
    public ResponseEntity<ApiResponse<ThirdParty>> getByEmail(@RequestParam String email) {
        // TODO: Implementar lógica para obtener por ID
        logger.info("Buscando conductor por email");
        try {
            ThirdParty thirdParty = this.thirdPartyService.getByEmail(email);
            return ResponseEntity.ok(new ApiResponse<>(true, "ThirdParty found", thirdParty));
        }catch (Exception e) {
            logger.error("Error al encontrar conductor por email: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error thirdPparty not found", null));
        }
    }

    @GetMapping("/getList")
    public ResponseEntity<ApiResponse<List<ThirdPartyMinimalResponse>>> getListByTypeThirdParty(
            @RequestParam String typeThirdParty,
            @RequestParam String category) {
        logger.info("Buscando terceros por tipo de tercero y categoria");
        try {
            List<ThirdPartyMinimalResponse> thirdParty = this.thirdPartyService.getListByTypeThirdParty(typeThirdParty, category);
            return ResponseEntity.ok(new ApiResponse<>(true, "List thirdParty found", thirdParty));
        }catch (Exception e) {
            logger.error("Error al encontrar conductor por ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error thirdParty not found", null));
        }
    }

}
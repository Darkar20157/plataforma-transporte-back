package com.bussiness.rey.leon.plattaform.controller.vehicle;

import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.storage.StorageService;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleDocumentService;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleDocumentController {

    private final VehicleService vehicleService;

    private final VehicleDocumentService vehicleDocumentService;

    private final StorageService storageService;


    public VehicleDocumentController(VehicleService vehicleService, VehicleDocumentService vehicleDocumentService, StorageService storageService) {
        this.vehicleService = vehicleService;
        this.vehicleDocumentService = vehicleDocumentService;
        this.storageService = storageService;
    }

    @PostMapping("/{vehicleId}/documents")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadDocument(
            @PathVariable Long vehicleId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") VehicleDocumentType type,
            @RequestParam(value = "registrationDate", required = false) Date registrationDate,
            @RequestParam(value = "expeditionDate", required = false) Date expeditionDate,
            @RequestParam(value = "operationCardNro", required = false) Integer operationCardNro,
            @RequestParam(value = "effectiveStartDate", required = false) Date effectiveStartDate,
            @RequestParam(value = "effectiveEndDate", required = false) Date effectiveEndDate,
            @RequestParam(value = "dateAllDocuments", required = false) Date dateAllDocuments
    ) {

        String[] documentsRequired = {
                VehicleDocumentType.TRANSIT_LICENSE.name(),
                VehicleDocumentType.OPERATION_CARD.name(),
                VehicleDocumentType.SOAT.name(),
                VehicleDocumentType.POLICY_RCC_AND_RCE.name(),
                VehicleDocumentType.TECHNOMECHANICS.name(),
                VehicleDocumentType.PREVENT.name()
        };

        try {
            Vehicle vehicle = this.vehicleService.getById(vehicleId);

            String filePath = this.storageService.storeFile(file, type, vehicleId, "vehicle", documentsRequired);

            String[] pathAndExtension = filePath.split("\\.");
            VehicleDocument vehicleDocument = new VehicleDocument();
            VehicleDocument existVehicleDocument = this.vehicleDocumentService.getByVehicleDocument(type, pathAndExtension[0]);
            if (existVehicleDocument != null && !Arrays.asList(documentsRequired).contains(type)) {
                vehicleDocument.setId(existVehicleDocument.getId());
            }
            vehicleDocument.setVehicleDocumentType(type);
            vehicleDocument.setRegistrationDate(registrationDate);
            vehicleDocument.setExpeditionDate(expeditionDate);
            vehicleDocument.setOperationCardNro(operationCardNro);
            vehicleDocument.setEffectiveStartDate(effectiveStartDate);
            vehicleDocument.setEffectiveEndDate(effectiveEndDate);
            vehicleDocument.setDateAllDocuments(dateAllDocuments);

            vehicleDocument.setUrl(pathAndExtension[0]);
            vehicleDocument.setFilename(file.getOriginalFilename());
            vehicleDocument.setFileType(pathAndExtension[1]);
            vehicleDocument.setFileSize(file.getSize());
            vehicleDocument.setVehicle(vehicle);

            if (existVehicleDocument != null) {
                vehicleDocument.setCreateDate(existVehicleDocument.getCreateDate());
                vehicleDocument.setUpdateDate(existVehicleDocument.getUpdateDate());
                vehicleDocument.setState(existVehicleDocument.getState());
                this.vehicleDocumentService.update(vehicleDocument.getId(), vehicleDocument);
            }else {
                this.vehicleDocumentService.create(vehicleDocument);
            }
            Map<String, String> upload = new HashMap<>();
            upload.put("id", vehicleId.toString());
            upload.put("path", filePath);
            return ResponseEntity.ok(new ApiResponse<>(true, "El archivo fue almacenado correctamente", upload));
        }catch (Exception ex) {
            Map<String, String> error = new HashMap<>();
            error.put("id", vehicleId.toString());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, ex.getMessage(), error));
        }
    }

    @DeleteMapping("/{documentId}/documents")
    public ResponseEntity<ApiResponse<Map<String, String>>> deleteDocument(@PathVariable Long documentId) {
        try{
            VehicleDocument vehicleDocument = this.vehicleDocumentService.getById(documentId);
            if (vehicleDocument == null) {
                throw new RuntimeException("Not found document vehicle");
            }
            this.storageService.deleteFileWithFolder(vehicleDocument.getUrl() + "." +vehicleDocument.getFileType());
            this.vehicleDocumentService.delete(vehicleDocument.getId());
            Map<String, String> upload = new HashMap<>();
            upload.put("id", documentId.toString());
            upload.put("path", vehicleDocument.getUrl());
            return ResponseEntity.ok(new ApiResponse<>(true, "El archivo fue almacenado correctamente", upload));
        }catch (Exception ex) {
            Map<String, String> error = new HashMap<>();
            error.put("id", documentId.toString());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, ex.getMessage(), error));
        }
    }

}
package com.bussiness.rey.leon.plattaform.controller.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.storage.StorageService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ClientService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyDocumentService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/third-party/{thirdPartyId}/documents")
public class ThirdPartyDocumentController {

    private final StorageService storageService;

    private final ThirdPartyService thirdPartyService;

    private final ThirdPartyDocumentService thirdPartyDocumentService;

    public ThirdPartyDocumentController(StorageService storageService,
                                        ThirdPartyService thirdPartyService,
                                        ThirdPartyDocumentService thirdPartyDocumentService) {
        this.storageService = storageService;
        this.thirdPartyService = thirdPartyService;
        this.thirdPartyDocumentService = thirdPartyDocumentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadDocument(
            @PathVariable Long thirdPartyId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") DocumentType type,
            @RequestParam(value = "categoryLicense", required = false) String categoryLicense,
            @RequestParam(value = "drivingLicenseNumber", required = false) String drivingLicenseNumber,
            @RequestParam(value = "expirationDate", required = false) Date expirationDate,
            @RequestParam(value = "consultationDate", required = false) Date consultationDate,
            @RequestParam(value = "paymentPeriodDate", required = false) Date paymentPediodDate
    ) {
        try {
            ThirdParty thirdParty = this.thirdPartyService.getById(thirdPartyId);

            String filePath = this.storageService.storeFile(file, type, thirdParty.getId(), "third-party");

            String[] pathAndExtension = filePath.split("\\.");
            ThirdPartyDocument thirdPartyDocument = new ThirdPartyDocument();
            ThirdPartyDocument existThirdPartyDocument = this.thirdPartyDocumentService.getByDocumentType(type, pathAndExtension[0]);
            if (existThirdPartyDocument != null) {
                thirdPartyDocument.setId(existThirdPartyDocument.getId());
            }
            thirdPartyDocument.setCategoryLicense(categoryLicense);
            thirdPartyDocument.setDrivingLicenseNumber(drivingLicenseNumber);
            thirdPartyDocument.setExpirationDate(expirationDate);
            thirdPartyDocument.setConsultationDate(consultationDate);
            thirdPartyDocument.setPaymentPeriodDate(paymentPediodDate);
            thirdPartyDocument.setDocumentType(type);

            thirdPartyDocument.setUrl(pathAndExtension[0]);
            thirdPartyDocument.setFilename(file.getOriginalFilename());
            thirdPartyDocument.setFileType(pathAndExtension[1]);
            thirdPartyDocument.setFileSize(file.getSize());
            thirdPartyDocument.setThirdParty(thirdParty);

            if (existThirdPartyDocument != null) {
                thirdPartyDocument.setCreateDate(existThirdPartyDocument.getCreateDate());
                thirdPartyDocument.setUpdateDate(existThirdPartyDocument.getUpdateDate());
                thirdPartyDocument.setState(existThirdPartyDocument.getState());
                this.thirdPartyDocumentService.update(thirdPartyDocument.getId(), thirdPartyDocument);
            }else {
                this.thirdPartyDocumentService.create(thirdPartyDocument);
            }
            Map<String, String> upload = new HashMap<>();
            upload.put("id", thirdPartyId.toString());
            upload.put("path", filePath);
            return ResponseEntity.ok(new ApiResponse<>(true, "El archivo fue almacenado correctamente", upload));
        }catch (Exception ex) {
            Map<String, String> error = new HashMap<>();
            error.put("id", thirdPartyId.toString());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, ex.getMessage(), error));
        }
    }
}

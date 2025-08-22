package com.bussiness.rey.leon.plattaform.controller.fuec;

import com.bussiness.rey.leon.plattaform.dto.fuec.FuecDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecListResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecRequest;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.response.ApiResponse;
import com.bussiness.rey.leon.plattaform.service.GenerateDocumentFuecService;
import com.bussiness.rey.leon.plattaform.service.fuec.FuecService;
import com.bussiness.rey.leon.plattaform.utils.ManagerFilesToResources;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/fuec")
public class FuecController {

    @Value("${app.pdf.storage.path.local}")
    private String pdfStoragePath;

    @Autowired
    private FuecService fuecService;

    @Autowired
    private GenerateDocumentFuecService generateDocumentFuecService;

    // Obtener todos
    @GetMapping
    public ResponseEntity<ApiResponse<Page<FuecListResponse>>> getAll(Pageable pageable, @RequestParam String search) {
        try {
            Page<FuecListResponse> items = this.fuecService.getAll(pageable, search);
            return ResponseEntity.ok(new ApiResponse<>(true, "List retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse<>(false, "Error retrieving list: " + e.getMessage(), null));
        }
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FuecDetailResponse>> getById(@PathVariable Long id) {
        try {
            FuecDetailResponse item = this.fuecService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Item found", item));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Error: item not found", null));
        }
    }

    @GetMapping("fuec-nro/{fuecCod}")
    public ResponseEntity<byte[]> searchFuecByCodNro(@PathVariable String fuecCod) {
        try {
            Fuec fuec = this.fuecService.getFuecByCod(fuecCod);
            String qrImage = this.generateDocumentFuecService.generatedQrImage(pdfStoragePath + "/api/fuec/fuec-nro/"+fuecCod);
            byte [] pdfBytes = this.generateDocumentFuecService.generateDocumentByFuec(fuec, qrImage);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        }catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("download-document/{fuecId}")
    public ResponseEntity<?> downloadFileByCodFuec(@PathVariable Long fuecId) {
        try {
            Fuec fuec = this.fuecService.findEntityById(fuecId);
            String qrImage = this.generateDocumentFuecService.generatedQrImage(pdfStoragePath + "/api/fuec/fuec-nro/"+fuec.getFuecCodComplete());
            byte [] pdfBytes = this.generateDocumentFuecService.generateDocumentByFuec(fuec, qrImage);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        }catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(true, "Error al descargar el FUEC: "+e.getMessage(), null));
        }
    }

    // Crear nuevo
    @PostMapping
    public ResponseEntity<ApiResponse<Fuec>> create(@RequestBody FuecRequest request) {
        try {
            Fuec created = this.fuecService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Item created successfully", created));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Error creating item: " + e.getMessage(), null));
        }
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Fuec>> update(@PathVariable Long id, @RequestBody FuecRequest request) {
        try {
            Fuec updated = this.fuecService.update(id, request);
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
            this.fuecService.delete(id);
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
}
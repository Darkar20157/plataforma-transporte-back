package com.bussiness.rey.leon.plattaform.controller;

import com.bussiness.rey.leon.plattaform.service.GenerateDocumentFuecService;
import com.bussiness.rey.leon.plattaform.utils.ManagerFilesToResources;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/document-fuec")
public class GenerateDocumentFuec {

    @Value("app.pdf.storage.path.local")
    private String pdfStoragePath;

    @Autowired
    private GenerateDocumentFuecService generateDocumentFuecService;

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadFile() {
        try {
            byte [] pdfBytes = generateDocumentFuecService.generateDocument();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/downloadFuec/{codFuec}")
    public ResponseEntity<byte[]> downloadFileByCodFuec(@PathVariable String codFuec) {
        try {
            byte[] pdfBytes = ManagerFilesToResources.readPdfToResources(codFuec);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        }catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/generateFuecByExcel")
    public ResponseEntity<byte[]> downloadFileWithDataPlain(@RequestParam("file")MultipartFile multipartFile) throws IOException {
        try {
            InputStreamReader reader = new InputStreamReader(multipartFile.getInputStream(), StandardCharsets.UTF_8);
            CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            List<String> headers = parser.getHeaderNames();
            List<CSVRecord> records = parser.getRecords();

            StringBuilder filename = new StringBuilder();
            int limit = Math.min(6, records.get(0).size());
            for (int i = 0; i < limit; i++) {
                filename.append(records.get(0).get(i));
            }
            filename.append(".pdf");
            byte[] pdfExist = ManagerFilesToResources.readPdfToResources(filename.toString());
            if(pdfExist != null) {
                throw new RuntimeException("Ya existe este documento con el codigo de FUEC");
            }
            String qrImage = "";
            qrImage = this.generateDocumentFuecService.generatedQrImage(records.get(0).get(46));
            byte [] pdfBytes = this.generateDocumentFuecService.generateDocumentWithFilePlain(headers, records, qrImage);
            //ManagerFilesToResources.savePdfToResources(pdfBytes, filename.toString());
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\\\"\" + filename.toString() + \"\\\"")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(("Error interno del servidor: " + e.getMessage()).getBytes(StandardCharsets.UTF_8));
        }
    }

    @PostMapping("/saludo")
    public ResponseEntity<String> saludo(@RequestBody List<String> data) {
        return ResponseEntity.ok("Hello "+data.get(0)+" How are you?");
    }
}
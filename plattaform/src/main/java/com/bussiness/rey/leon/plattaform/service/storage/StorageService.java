package com.bussiness.rey.leon.plattaform.service.storage;

import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface StorageService {

    String storeFile(MultipartFile file, DocumentType type, Long index, String typeFolder) throws IOException;

    String storeFile(MultipartFile file, VehicleDocumentType type, Long index, String typeFolder, String[] documentsRequired) throws IOException;

    void deleteFileWithFolder(String url);

}

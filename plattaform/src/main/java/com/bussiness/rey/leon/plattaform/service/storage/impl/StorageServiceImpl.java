package com.bussiness.rey.leon.plattaform.service.storage.impl;

import com.bussiness.rey.leon.plattaform.config.StorageProperties;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.bussiness.rey.leon.plattaform.service.storage.StorageService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class StorageServiceImpl implements StorageService {

    private final StorageProperties storageProperties;

    public StorageServiceImpl(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @Override
    public String storeFile(MultipartFile file, DocumentType type, Long index, String typeFolder) throws IOException {
        return store(file, type.name(), index, typeFolder, new String[0]);
    }

    @Override
    public String storeFile(MultipartFile file, VehicleDocumentType type, Long index, String typeFolder, String[] documentsRequired) throws IOException {
        return store(file, type.name(), index, typeFolder, documentsRequired);
    }

    @Override
    public void deleteFileWithFolder(String url) {
        try {
            Path basePath = Paths.get(storageProperties.getPath()).toAbsolutePath();
            Path fullPath = basePath.resolve(url);

            File file = new File(fullPath.toUri());
            if (file.exists()) {
                file.delete();
            }
        }catch (Exception ex) {
            throw ex;
        }
    }

    private String store(MultipartFile file, String type, Long index, String typeFolder, String[] documentsRequired) throws IOException {
        try {
            Path basePath = Paths.get(storageProperties.getPath()).toAbsolutePath();
            Path fullPath = basePath
                    .resolve(typeFolder)
                    .resolve(String.valueOf(index))
                    .resolve(type.toString().toLowerCase());

            Files.createDirectories(fullPath);
            if (type == "AVATAR" || type == "IMAGE" && Files.exists(fullPath)) {
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(fullPath)) {
                    for (Path filePath : stream) {
                        Files.deleteIfExists(filePath);
                    }
                }
            }
            String lastFiles = "";
            if (documentsRequired.length > 0) {
                File folder = new File(fullPath.toUri());
                String[] files = folder.list();
                lastFiles = String.valueOf((files.length + 1));
            }
            String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            String cleanName = StringUtils.cleanPath(type.toString().toLowerCase() + "_" + lastFiles + extension);
            Path destination = fullPath.resolve(cleanName);
            file.transferTo(destination);
            return basePath.relativize(destination).toString().replace("\\", "/");
        }catch (IOException ex) {
            throw ex;
        }
    }
}

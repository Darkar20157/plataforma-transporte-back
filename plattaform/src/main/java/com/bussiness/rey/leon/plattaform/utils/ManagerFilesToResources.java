package com.bussiness.rey.leon.plattaform.utils;

import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ManagerFilesToResources {

    private static String URL_RESOURCES = "src/main/resources";

    public static void savePdfToResources(byte[] pdfBytes, String filename) {
        try {
            Path resourcesPath = Paths.get(URL_RESOURCES + "/files/pdfs");
            if (!Files.exists(resourcesPath)){
                Files.createDirectories(resourcesPath);
            }
            Files.write(resourcesPath.resolve(filename), pdfBytes);
        }catch (IOException ioEx){
            throw new RuntimeException(ioEx);
        }
    }

    public static byte[] readPdfToResources(String filename) {
        try {
            Path filePath = Paths.get(URL_RESOURCES + "/files/pdfs", filename);
            return Files.readAllBytes(filePath);
        }catch (Exception ex) {
            return null;
        }
    }
}

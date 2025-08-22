package com.bussiness.rey.leon.plattaform.service;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.utils.GenerateFuec;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.google.zxing.WriterException;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.http.HttpClient;
import java.util.*;

@Service
public class GenerateDocumentFuecServiceImpl implements GenerateDocumentFuecService {

    @Value("${app.templates.path}")
    private String externalPath;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Override
    public byte[] generateDocument() throws IOException {
        String htmlPath = this.externalPath+"/html/fuec_document.html";
        byte[] pdfGenerated = GenerateFuec.renderHtml(htmlPath, new ArrayList<>(), new ArrayList<>(), null);
        return pdfGenerated;
    }

    public byte[] generateDocumentByFuec(Fuec fuec, String qrCode) throws IOException {
        String htmlPath = this.externalPath+"/html/fuec_document.html";
        byte[] pdfGenerated = GenerateFuec.renderHtmlFuec(htmlPath, fuec, qrCode);
        return pdfGenerated;
    }

    @Override
    public String generatedQrImage(String content) throws WriterException, IOException {
        int sizeX = 1600;
        int sizeY = 1600;
        BufferedImage qrCode  = GenerateFuec.renderQrCode(this.externalPath+"/img/logo-qr.jpg", sizeX, sizeY, content);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(qrCode, "PNG", baos);
        byte[] imageBytes = baos.toByteArray();
        String base64Image = Base64.getEncoder().encodeToString(imageBytes);
        return "data:image/png:base64,"+ base64Image;
    }

    @Override
    public byte[] generateDocumentWithFilePlain(List<String> headers, List<CSVRecord> csvRecords, String qrImage) throws IOException {
        String htmlPath = this.externalPath+"/html/fuec_document.html";
        byte[] pdfGenerated = GenerateFuec.renderHtml(htmlPath, headers, csvRecords, qrImage);
        return pdfGenerated;
    }


}

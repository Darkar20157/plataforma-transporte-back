package com.bussiness.rey.leon.plattaform.service;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.google.zxing.WriterException;
import com.lowagie.text.Header;
import org.apache.commons.csv.CSVRecord;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

public interface GenerateDocumentFuecService {

    byte[] generateDocument() throws IOException;

    byte[] generateDocumentByFuec(Fuec fuec, String qrCode) throws IOException;

    String generatedQrImage(String content) throws WriterException, IOException;

    byte[] generateDocumentWithFilePlain(List<String> headers, List<CSVRecord> csvRecords, String qrImage) throws IOException;
}

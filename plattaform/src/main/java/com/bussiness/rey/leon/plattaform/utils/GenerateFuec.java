package com.bussiness.rey.leon.plattaform.utils;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeProvider;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.lowagie.text.pdf.BaseFont;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.text.StringEscapeUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.List;

public class GenerateFuec {

    public static byte[] renderHtml(String htmlTemplatePath, List<String> headers, List<CSVRecord> csvRecords, String qrImage) throws IOException {
        String html = readHtmlTemplate(htmlTemplatePath);
        for (String header: headers) {
            if (csvRecords.get(0).get(header).equals("")){
                html = html.replace("{{"+header+"}}", "-");
            }else{
                html = html.replace("{{"+header+"}}", csvRecords.get(0).get(headers.indexOf(header)));
            }
        }
        html = html.replace("{{QR_CODE}}", qrImage);
        byte[] pdf = generatePdf(html);
        return pdf;
    }

    public static byte[] renderHtmlFuec(String htmlTemplatePath, Fuec fuec, String qrImage) throws IOException {
        String html = readHtmlTemplate(htmlTemplatePath);
        html = html.replace("{{COD_FUEC}}", "425");
        html = html.replace("{{NRO_FUEC_RES}}", "0087");
        html = html.replace("{{NRO_FUEC_LAST_YEAR}}", "20");
        html = html.replace("{{NRO_FUEC_YEAR_CONTRACT}}", "2025");
        html = html.replace("{{NRO_FUEC_CONTRACT_NRO}}",  fuec.getContract().getContractNro());
        html = html.replace("{{NRO_FUEC_EXTRACT_NRO}}", fuec.getFuecExtractNro());

        html = html.replace("{{SOCIAL_REASON}}", "TRANSPORTES REY LEON S.A.S.");
        html = html.replace("{{NIT}}", "901277448 - 3");
        html = html.replace("{{CONTRACT_NRO}}", fuec.getContract().getContractNro());
        if (Strings.isNotBlank(fuec.getContract().getClient().getThirdPartyClient().getBusinessName())) {
            html = html.replace("{{CONTRACTOR_NAME}}", fuec.getContract().getClient().getThirdPartyClient().getBusinessName());
        }else{
            html = html.replace("{{CONTRACTOR_NAME}}",
                    StringEscapeUtils.escapeXml11(fuec.getContract().getClient().getThirdPartyClient().getFirstName()) + "\n"+
                            StringEscapeUtils.escapeXml11(fuec.getContract().getClient().getThirdPartyClient().getSecondName())+ "\n"+
                            StringEscapeUtils.escapeXml11(fuec.getContract().getClient().getThirdPartyClient().getLastName())+ "\n"+
                            StringEscapeUtils.escapeXml11(fuec.getContract().getClient().getThirdPartyClient().getSecondLastName())+ "\n"
            );
        }
        html = html.replace("{{NIT_CC}}", fuec.getContract().getClient().getThirdPartyClient().getDocumentNro());
        html = html.replace("{{OBJECT_CONTRACT}}", StringEscapeUtils.escapeXml11(fuec.getContract().getObjectContract()));
        if(fuec.getVehicle().getProvider().getTypeProvider() == TypeProvider.CONVENTION) {
            html = html.replace("{{CONVENTION_NAMES}}", StringEscapeUtils.escapeXml11(fuec.getProvider().getThirdPartyProvider().getFirstName() + " "+ fuec.getVehicle().getProvider().getThirdPartyProvider().getLastName()));
            html = html.replace("{{CONVENTION_NIT}}", fuec.getProvider().getThirdPartyProvider().getDocumentNro());
        }else {
            html = html.replace("{{CONVENTION_NAMES}}", "-");
            html = html.replace("{{CONVENTION_NIT}}", "-");
        }

        //Formateamos Date por LocalDate initialDate
        LocalDate initialDate = fuec.getInitialDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        html = html.replace("{{INITIAL_DATE_DAY}}", String.valueOf(initialDate.getDayOfMonth()));
        html = html.replace("{{INITIAL_DATE_MONTH}}", String.valueOf(initialDate.getMonthValue()));
        html = html.replace("{{INITIAL_DATE_YEAR}}", String.valueOf(initialDate.getYear()));

        //Formateamos Date por LocalDate endDate
        LocalDate endDate = fuec.getEndDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        html = html.replace("{{WIND_DATE_DAY}}", String.valueOf(endDate.getDayOfMonth()));
        html = html.replace("{{WIND_DATE_MONTH}}", String.valueOf(endDate.getMonthValue()));
        html = html.replace("{{WIND_DATE_YEAR}}", String.valueOf(endDate.getYear()));

        html = html.replace("{{ORIGIN}}", StringEscapeUtils.escapeXml11(fuec.getOrigin()));
        html = html.replace("{{DESTINATION}}", StringEscapeUtils.escapeXml11(fuec.getDestination()));
        html = html.replace("{{ROUTE}}", StringEscapeUtils.escapeXml11(fuec.getRoute()));
        html = html.replace("{{TRAJECTORY}}", StringEscapeUtils.escapeXml11(fuec.getTrajectory()));
        html = html.replace("{{PLATE}}", StringEscapeUtils.escapeXml11(fuec.getVehicle().getPlate()));
        html = html.replace("{{MODEL}}", fuec.getVehicle().getModel());
        html = html.replace("{{BRAND}}", StringEscapeUtils.escapeXml11(fuec.getVehicle().getBrand()));
        html = html.replace("{{CLASS}}", StringEscapeUtils.escapeXml11(fuec.getVehicle().getVehicleClass()));
        html = html.replace("{{INTERNAL_NRO}}", fuec.getVehicle().getMovil());
        VehicleDocument vehicleDocument = fuec.getVehicle().getVehicleDocuments().stream()
                .filter(x -> x.getVehicleDocumentType() == VehicleDocumentType.OPERATION_CARD).findAny().orElse(null);
        if (vehicleDocument == null) {
            throw new RuntimeException("El vehiculo con placas: "+fuec.getVehicle().getPlate()+ " no tiene tarjeta de operación");
        }
        html = html.replace("{{OPERATION_CARD}}", vehicleDocument.getOperationCardNro().toString());
        int i = 1;
        for (Driver driver: fuec.getVehicle().getVehiclesDrivers()) {
            html = html.replace("{{DRIVER_NAMES_0"+i+"}}", StringEscapeUtils.escapeXml11(
                    driver.getThirdPartyDriver().getFirstName() + "\n" +
                    driver.getThirdPartyDriver().getSecondName() + "\n"+
                    driver.getThirdPartyDriver().getLastName() + "\n"+
                    driver.getThirdPartyDriver().getSecondLastName()
            ));
            html = html.replace("{{DRIVER_CC_0"+i+"}}", driver.getThirdPartyDriver().getDocumentNro());
            ThirdPartyDocument thirdPartyDocument = driver.getThirdPartyDriver().getThirdPartyDocument().stream()
                    .filter(x -> x.getDocumentType() == DocumentType.LICENSE).findFirst().orElse(null);
            if (thirdPartyDocument == null) {
                throw new RuntimeException("El conductor "+ driver.getThirdPartyDriver().getFirstName() +" "+driver.getThirdPartyDriver().getLastName() +" no posee licencia de conducción");
            }
            html = html.replace("{{DRIVING_LICENSE_0"+i+"}}", thirdPartyDocument.getDrivingLicenseNumber());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            html = html.replace("{{VALIDITY_0"+i+"}}",  sdf.format(thirdPartyDocument.getExpirationDate()));
            i++;
        }
        for(; i <= 3; i++) {
            html = html.replace("{{DRIVER_NAMES_0" + i + "}}", "-");
            html = html.replace("{{DRIVER_CC_0" + i + "}}", "-");
            html = html.replace("{{DRIVING_LICENSE_0" + i + "}}", "-");
            html = html.replace("{{VALIDITY_0" + i + "}}", "-");
        }
        html = html.replace("{{RESP_NAMES}}",  StringEscapeUtils.escapeXml11(
                fuec.getContract().getAdministrative().getThirdPartyAdministrative().getFirstName() + "\n"+
                        fuec.getContract().getAdministrative().getThirdPartyAdministrative().getSecondName()+ "\n"+
                        fuec.getContract().getAdministrative().getThirdPartyAdministrative().getLastName())+ "\n"+
                        fuec.getContract().getAdministrative().getThirdPartyAdministrative().getSecondLastName()

        );
        html = html.replace("{{RESP_CC}}", fuec.getContract().getAdministrative().getThirdPartyAdministrative().getDocumentNro());
        html = html.replace("{{RESP_ADDRESS}}", StringEscapeUtils.escapeXml11(fuec.getContract().getAdministrative().getThirdPartyAdministrative().getAddress()));
        html = html.replace("{{RESP_PHONE}}", fuec.getContract().getAdministrative().getThirdPartyAdministrative().getPhone());
        html = html.replace("{{QR_CODE}}", qrImage);
        byte[] pdf = generatePdf(html);
        return pdf;
    }

    public static BufferedImage renderQrCode(String imageStaticPath, int sizeX, int sizeY, String content) throws IOException, WriterException {
        // Configuración del QR
        Hashtable<EncodeHintType, Object> hints = new Hashtable<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 0);

        BitMatrix matrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, sizeX, sizeY, hints);
        BufferedImage qrImage = createDiamondQR(matrix, new Color(14, 51, 91), Color.WHITE, sizeX, sizeY);

        BufferedImage logo = readImageLogoStatic(imageStaticPath);

        // Redimensionar logo
        int logoWidth = sizeX / 4;
        int logoHeight = (int)(sizeX / 3);
        Image scaledLogo = logo.getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);

        // Insertar logo en el centro
        Graphics2D g = qrImage.createGraphics();
        int centerX = (qrImage.getWidth() - logoWidth) / 2;
        int centerY = (qrImage.getHeight() - logoHeight) / 2;
        g.drawImage(scaledLogo, centerX, centerY, null);
        g.dispose();

        return qrImage;
    }

    public static BufferedImage createDiamondQR(BitMatrix matrix, Color foreground, Color background, int sizeX, int sizeY) {
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        int pixelSize = Math.min(sizeX / matrix.getWidth(), sizeY / matrix.getHeight());

        BufferedImage image = new BufferedImage(width * pixelSize, height * pixelSize, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(background);
        g.fillRect(0, 0, width * pixelSize, height * pixelSize);

        // 1. Dibuja primero los diamantes (excepto en los eyes)
        g.setColor(foreground);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (isInEye(x, y, width, height)) continue;
                if (matrix.get(x, y)) {
                    int px = x * pixelSize;
                    int py = y * pixelSize;
                    Polygon diamond = new Polygon();
                    diamond.addPoint(px + pixelSize / 2, py);
                    diamond.addPoint(px + pixelSize, py + pixelSize / 2);
                    diamond.addPoint(px + pixelSize / 2, py + pixelSize);
                    diamond.addPoint(px, py + pixelSize / 2);
                    g.fillPolygon(diamond);
                }
            }
        }

//        // 2. Dibuja los "eyes" personalizados encima de los diamantes
//        drawCustomEye(g, 0, 0, pixelSize, foreground, background); // Superior izquierda
//        drawCustomEye(g, (width - 7) * pixelSize, 0, pixelSize, foreground, background); // Superior derecha
//        drawCustomEye(g, 0, (height - 7) * pixelSize, pixelSize, foreground, background); // Inferior izquierda

        g.dispose();
        return image;
    }

    // Dibuja un "eye" personalizado en la posición (startX, startY)
    private static void drawCustomEye(Graphics2D g, int startX, int startY, int pixelSize, Color foreground, Color background) {
        int eyeSize = 7 * pixelSize;
        int outerSize = eyeSize;
        int innerSize = 5 * pixelSize;
        int centerSize = 3 * pixelSize;

        // Outer (negro)
        g.setColor(foreground);
        g.fillRoundRect(startX, startY, outerSize, outerSize, pixelSize * 2, pixelSize * 2);

        // Middle (blanco)
        g.setColor(background);
        g.fillRoundRect(startX + pixelSize, startY + pixelSize, innerSize, innerSize, pixelSize * 2, pixelSize * 2);

        // Center (negro)
        g.setColor(foreground);
        g.fillRoundRect(startX + 2 * pixelSize, startY + 2 * pixelSize, centerSize, centerSize, pixelSize * 2, pixelSize * 2);
    }

    // Verifica si la posición (x, y) está dentro de alguno de los "eyes"
    private static boolean isInEye(int x, int y, int width, int height) {
        // Ojo superior izquierdo
        if (x >= 0 && x < 7 && y >= 0 && y < 7) return true;
        // Ojo superior derecho
        if (x >= width - 7 && x < width && y >= 0 && y < 7) return true;
        // Ojo inferior izquierdo
        if (x >= 0 && x < 7 && y >= height - 7 && y < height) return true;
        return false;
    }

    private static String readHtmlTemplate(String htmlTemplatePath) throws IOException {
        if (htmlTemplatePath.startsWith("/") || htmlTemplatePath.contains(":")) {
            File file = new File(htmlTemplatePath);
            if (!file.exists()) {
                throw new FileNotFoundException("No se encontró el template HTML en sistema de archivos: " + htmlTemplatePath);
            }
            return Files.readString(file.toPath(), StandardCharsets.UTF_8);
        }

        InputStream inputStream = GenerateFuec.class.getClassLoader().getResourceAsStream(htmlTemplatePath);
        if (inputStream == null) {
            throw new FileNotFoundException("No se encontró el template HTML en el classpath: " + htmlTemplatePath);
        }

        return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
    }

    private static byte[] generatePdf(String html) throws IOException {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            String baseUrl = resolveBaseUrl();
            renderer.setDocumentFromString(html, baseUrl);
            renderer.layout();
            renderer.createPDF(outputStream);
            return outputStream.toByteArray();
        }catch (Exception ex) {
            System.out.print("Error:"+ex);
            throw ex;
        }
    }

    private static BufferedImage readImageLogoStatic(String imagePath) throws IOException {
        BufferedImage logo;
        if (imagePath.startsWith("/")) {
            File file = new File(imagePath);
            if (!file.exists()) {
                throw new FileNotFoundException("Logo no encontrado en sistema de archivos: " + imagePath);
            }
            logo = ImageIO.read(file);
        } else {
            InputStream stream = GenerateFuec.class.getClassLoader().getResourceAsStream(imagePath);
            if (stream == null) {
                throw new FileNotFoundException("Logo no encontrado en classpath: " + imagePath);
            }
            logo = ImageIO.read(stream);
        }

        return logo;
    }

    private static String resolveBaseUrl() {
        Path localPath = Paths.get("src/main/resources/static/html");
        Path containerPath = Paths.get("/opt/app/static/html");
        if (Files.exists(localPath)) {
            return localPath.toUri().toString();
        } else if (Files.exists(containerPath)) {
            return containerPath.toUri().toString();
        } else {
            throw new IllegalStateException("Posible error: No se encontraron recursos estáticos en rutas conocidas.");
        }
    }
}

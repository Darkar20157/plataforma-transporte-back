package com.bussiness.rey.leon.plattaform.dto.vehicle;

import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;

import java.util.Date;

public class VehicleDocumentRequest {

    private Long id;

    private Date registrationDate;

    private Date expeditionDate;

    private Integer operationCardNro;

    private Date effectiveStartDate;

    private Date effectiveEndDate;

    private Date dateAllDocuments;

    private VehicleDocumentType vehicleDocumentType;

    private String url;

    private String filename;

    private String fileType;

    private Long fileSize;

    private Long vehicleId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public Date getExpeditionDate() {
        return expeditionDate;
    }

    public void setExpeditionDate(Date expeditionDate) {
        this.expeditionDate = expeditionDate;
    }

    public Integer getOperationCardNro() {
        return operationCardNro;
    }

    public void setOperationCardNro(Integer operationCardNro) {
        this.operationCardNro = operationCardNro;
    }

    public Date getEffectiveStartDate() {
        return effectiveStartDate;
    }

    public void setEffectiveStartDate(Date effectiveStartDate) {
        this.effectiveStartDate = effectiveStartDate;
    }

    public Date getEffectiveEndDate() {
        return effectiveEndDate;
    }

    public void setEffectiveEndDate(Date effectiveEndDate) {
        this.effectiveEndDate = effectiveEndDate;
    }

    public Date getDateAllDocuments() {
        return dateAllDocuments;
    }

    public void setDateAllDocuments(Date dateAllDocuments) {
        this.dateAllDocuments = dateAllDocuments;
    }

    public VehicleDocumentType getVehicleDocumentType() {
        return vehicleDocumentType;
    }

    public void setVehicleDocumentType(VehicleDocumentType vehicleDocumentType) {
        this.vehicleDocumentType = vehicleDocumentType;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }
}

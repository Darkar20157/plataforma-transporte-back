package com.bussiness.rey.leon.plattaform.model.vehicle;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "vehicle_documents")
public class VehicleDocument extends EntityMain {

    @Column(nullable = true)
    private Date registrationDate;

    @Column(nullable = true)
    private Date expeditionDate;

    @Column(nullable = true)
    private Integer operationCardNro;

    @Column(nullable = true)
    private Date effectiveStartDate;

    @Column(nullable = true)
    private Date effectiveEndDate;

    @Column(nullable = true)
    private Date dateAllDocuments;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private VehicleDocumentType vehicleDocumentType;

    @Column(nullable = true)
    private String url;

    @Column(nullable = true)
    private String filename;

    @Column(nullable = true)
    private String fileType;

    @Column(nullable = true)
    private Long fileSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    @JsonBackReference("vehicle-documents")
    private Vehicle vehicle;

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

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
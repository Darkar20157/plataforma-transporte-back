package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "third_party_documents")
public class ThirdPartyDocument extends EntityMain {

    @Column(nullable = true, length = 3)
    private String categoryLicense;

    @Column(nullable = true)
    private String drivingLicenseNumber;

    @Column(nullable = true)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date expirationDate;

    @Column(nullable = true)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date consultationDate;

    @Column(nullable = true)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date paymentPeriodDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private DocumentType documentType;

    @Column(nullable = true)
    private String url;

    @Column(nullable = true)
    private String filename;

    @Column(nullable = true)
    private String fileType;

    @Column(nullable = true)
    private Long fileSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "third_party_id", nullable = false)
    @JsonBackReference("third-party-documents")
    private ThirdParty thirdParty;

    public String getCategoryLicense() {
        return categoryLicense;
    }

    public void setCategoryLicense(String categoryLicense) {
        this.categoryLicense = categoryLicense;
    }

    public String getDrivingLicenseNumber() {
        return drivingLicenseNumber;
    }

    public void setDrivingLicenseNumber(String drivingLicenseNumber) {
        this.drivingLicenseNumber = drivingLicenseNumber;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Date getConsultationDate() {
        return consultationDate;
    }

    public void setConsultationDate(Date consultationDate) {
        this.consultationDate = consultationDate;
    }

    public Date getPaymentPeriodDate() {
        return paymentPeriodDate;
    }

    public void setPaymentPeriodDate(Date paymentPeriodDate) {
        this.paymentPeriodDate = paymentPeriodDate;
    }

    public DocumentType getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentType documentType) {
        this.documentType = documentType;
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

    public ThirdParty getThirdParty() {
        return thirdParty;
    }

    public void setThirdParty(ThirdParty thirdParty) {
        this.thirdParty = thirdParty;
    }
}
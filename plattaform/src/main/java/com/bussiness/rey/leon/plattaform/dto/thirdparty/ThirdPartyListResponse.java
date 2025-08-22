package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public class ThirdPartyListResponse {

    private Long id;

    private Boolean state;

    private String typeDocument;

    private String documentNro;

    private Integer verificationDigit;

    private String firstName;

    private String secondName;

    private String lastName;

    private String secondLastName;

    private String businessName;

    private String address;

    private String phone;

    private String email;

    private Set<ThirdPartyDocument> thirdPartyDocument;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getDocumentNro() {
        return documentNro;
    }

    public void setDocumentNro(String documentNro) {
        this.documentNro = documentNro;
    }

    public Integer getVerificationDigit() {
        return verificationDigit;
    }

    public void setVerificationDigit(Integer verificationDigit) {
        this.verificationDigit = verificationDigit;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<ThirdPartyDocument> getThirdPartyDocument() {
        return thirdPartyDocument;
    }

    public void setThirdPartyDocument(Set<ThirdPartyDocument> thirdPartyDocument) {
        this.thirdPartyDocument = thirdPartyDocument;
    }
}

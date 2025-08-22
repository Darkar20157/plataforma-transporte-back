package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ThirdPartyRequest {

    private Long id;

    @Valid
    private Boolean state;

    @Valid
    @NotBlank(message = "Tienes que agregar un tipo de documento")
    private String typeDocument;

    @Valid
    @NotBlank(message = "Tienes que agregar un numero de documento")
    private String documentNro;

    private Integer verificationDigit;

    private String firstName;

    private String secondName;

    private String lastName;

    private String secondLastName;

    private String businessName;

    @Valid
    @NotBlank(message = "Tienes que agregar una direccion")
    private String address;

    @Valid
    @NotBlank(message = "Tienes que agregar una numero de celular")
    private String phone;

    @Valid
    @NotBlank(message = "Tienes que agregar un email")
    @Email(message = "El correo electronico no es valido")
    private String email;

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
}

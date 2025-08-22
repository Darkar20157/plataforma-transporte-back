package com.bussiness.rey.leon.plattaform.dto.contract;

import com.bussiness.rey.leon.plattaform.model.contract.enums.TypeContracts;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ContractRequest {

    private Long id;

    @Size(message = "No puede tener más de 5 caracteres", max = 5)
    private String internalNumberContract;

    @NotNull(message = "El tipo de contrato es obligatorio")
    private TypeContracts typeContract;

    @NotNull(message = "La fecha de registro es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date registrationDate;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date initialDate;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date endDate;

    @NotBlank(message = "El objeto del contrato es obligatorio")
    @Size(message = "No puede tener más de 200 caracteres", max = 200)
    private String objectContract;

    @Valid
    @NotNull(message = "Debes agregar un cliente para crear un contrato")
    private ClientRef client;

    @Valid
    @NotNull(message = "Debes agregar un tercero administrativo")
    private AdministrativeRef administrative;

    // DTOs anidados para referencias por ID
    public static class ClientRef {
        @NotNull(message = "El ID del cliente es obligatorio")
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    public static class AdministrativeRef {
        @NotNull(message = "El ID del tercero administrativo es obligatorio")
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInternalNumberContract() {
        return internalNumberContract;
    }

    public void setInternalNumberContract(String internalNumberContract) {
        this.internalNumberContract = internalNumberContract;
    }

    public TypeContracts getTypeContract() {
        return typeContract;
    }

    public void setTypeContract(TypeContracts typeContract) {
        this.typeContract = typeContract;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public Date getInitialDate() {
        return initialDate;
    }

    public void setInitialDate(Date initialDate) {
        this.initialDate = initialDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getObjectContract() {
        return objectContract;
    }

    public void setObjectContract(String objectContract) {
        this.objectContract = objectContract;
    }

    public ClientRef getClient() {
        return client;
    }

    public void setClient(ClientRef client) {
        this.client = client;
    }

    public AdministrativeRef getAdministrative() {
        return administrative;
    }

    public void setAdministrative(AdministrativeRef administrative) {
        this.administrative = administrative;
    }
}

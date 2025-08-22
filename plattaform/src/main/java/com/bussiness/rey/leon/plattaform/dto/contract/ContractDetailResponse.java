package com.bussiness.rey.leon.plattaform.dto.contract;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeSummaryRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientSummaryResponse;
import com.bussiness.rey.leon.plattaform.model.contract.enums.TypeContracts;

import java.util.Date;

public class ContractDetailResponse {

    private Long id;

    private String contractNro;

    private String internalNumberContract;

    private TypeContracts typeContract;

    private Date registrationDate;

    private Date initialDate;

    private Date endDate;

    private String objectContract;

    private ClientSummaryResponse client;

    private AdministrativeSummaryRequest administrative;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContractNro() {
        return contractNro;
    }

    public void setContractNro(String contractNro) {
        this.contractNro = contractNro;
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

    public ClientSummaryResponse getClient() {
        return client;
    }

    public void setClient(ClientSummaryResponse client) {
        this.client = client;
    }

    public AdministrativeSummaryRequest getAdministrative() {
        return administrative;
    }

    public void setAdministrative(AdministrativeSummaryRequest administrative) {
        this.administrative = administrative;
    }
}

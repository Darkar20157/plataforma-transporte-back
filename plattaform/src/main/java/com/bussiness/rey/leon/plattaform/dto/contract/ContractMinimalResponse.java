package com.bussiness.rey.leon.plattaform.dto.contract;

public class ContractMinimalResponse {

    private Long id;

    private String contractNro;

    private String objectContract;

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

    public String getObjectContract() {
        return objectContract;
    }

    public void setObjectContract(String objectContract) {
        this.objectContract = objectContract;
    }
}

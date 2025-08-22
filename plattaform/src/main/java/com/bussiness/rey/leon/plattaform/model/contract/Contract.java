package com.bussiness.rey.leon.plattaform.model.contract;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.contract.enums.TypeContracts;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "contracts")
public class Contract extends EntityMain {

    @Column(nullable = false)
    private String contractNro;

    @Column(nullable = true)
    private String internalNumberContract;

    @Column(nullable = false)
    private TypeContracts typeContract;

    @Column(nullable = false)
    private Date registrationDate;

    @Column(nullable = false)
    private Date initialDate;

    @Column(nullable = false)
    private Date endDate;

    @Column(nullable = false, length = 200)
    private String objectContract;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "administrative_id", nullable = false)
    private Administrative administrative;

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

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Administrative getAdministrative() {
        return administrative;
    }

    public void setAdministrative(Administrative administrative) {
        this.administrative = administrative;
    }
}
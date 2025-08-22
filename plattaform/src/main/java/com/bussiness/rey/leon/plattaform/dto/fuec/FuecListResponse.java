package com.bussiness.rey.leon.plattaform.dto.fuec;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import jakarta.persistence.Column;

import java.util.Date;

public class FuecListResponse {

    private Long id;

    private String fuecCodComplete;

    private String fuecExtractNro;

    private Date registrationDate;

    private Date initialDate;

    private Date endDate;

    private String origin;

    private String destination;

    private String route;

    private String trajectory;

    private ContractMinimalResponse contract;

    private VehicleMinimalResponse vehicle;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFuecCodComplete() {
        return fuecCodComplete;
    }

    public void setFuecCodComplete(String fuecCodComplete) {
        this.fuecCodComplete = fuecCodComplete;
    }

    public String getFuecExtractNro() {
        return fuecExtractNro;
    }

    public void setFuecExtractNro(String fuecExtractNro) {
        this.fuecExtractNro = fuecExtractNro;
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

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getTrajectory() {
        return trajectory;
    }

    public void setTrajectory(String trajectory) {
        this.trajectory = trajectory;
    }

    public ContractMinimalResponse getContract() {
        return contract;
    }

    public void setContract(ContractMinimalResponse contract) {
        this.contract = contract;
    }

    public VehicleMinimalResponse getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehicleMinimalResponse vehicle) {
        this.vehicle = vehicle;
    }
}

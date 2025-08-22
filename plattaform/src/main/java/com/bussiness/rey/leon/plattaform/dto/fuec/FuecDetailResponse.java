package com.bussiness.rey.leon.plattaform.dto.fuec;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.*;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleSummaryResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;

import java.util.Date;
import java.util.Set;

public class FuecDetailResponse {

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

    private ContractDetailResponse contract;

    private VehicleSummaryResponse vehicle;

    private OwnerSummaryResponse owner;

    private AdministrativeSummaryRequest administrative;

    private ProviderSummaryResponse provider;

    private Set<DriverSummaryRequest> fuecsDrivers;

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

    public ContractDetailResponse getContract() {
        return contract;
    }

    public void setContract(ContractDetailResponse contract) {
        this.contract = contract;
    }

    public VehicleSummaryResponse getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehicleSummaryResponse vehicle) {
        this.vehicle = vehicle;
    }

    public OwnerSummaryResponse getOwner() {
        return owner;
    }

    public void setOwner(OwnerSummaryResponse owner) {
        this.owner = owner;
    }

    public AdministrativeSummaryRequest getAdministrative() {
        return administrative;
    }

    public void setAdministrative(AdministrativeSummaryRequest administrative) {
        this.administrative = administrative;
    }

    public ProviderSummaryResponse getProvider() {
        return provider;
    }

    public void setProvider(ProviderSummaryResponse provider) {
        this.provider = provider;
    }

    public Set<DriverSummaryRequest> getFuecsDrivers() {
        return fuecsDrivers;
    }

    public void setFuecsDrivers(Set<DriverSummaryRequest> fuecsDrivers) {
        this.fuecsDrivers = fuecsDrivers;
    }
}

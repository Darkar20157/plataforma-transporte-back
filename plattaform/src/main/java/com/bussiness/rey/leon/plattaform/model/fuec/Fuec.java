package com.bussiness.rey.leon.plattaform.model.fuec;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import jakarta.persistence.*;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "fuec")
public class Fuec extends EntityMain {

    @Column
    private String fuecCodComplete;

    @Column
    private String fuecExtractNro;

    @Column
    private Date registrationDate;

    @Column(nullable = false)
    private Date initialDate;

    @Column(nullable = false)
    private Date endDate;

    @Column
    private String origin;

    @Column
    private String destination;

    @Column
    private String route;

    @Column
    private String trajectory;

    @ManyToOne
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "administrative_id", nullable = false)
    private Administrative administrative;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id", nullable = false)
    private Provider provider;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "fuec_driver",
            joinColumns = @JoinColumn(name = "fuec_id"),
            inverseJoinColumns = @JoinColumn(name = "driver_id")
    )
    private Set<Driver> fuecsDrivers;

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

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Administrative getAdministrative() {
        return administrative;
    }

    public void setAdministrative(Administrative administrative) {
        this.administrative = administrative;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Set<Driver> getFuecsDrivers() {
        return fuecsDrivers;
    }

    public void setFuecsDrivers(Set<Driver> fuecsDrivers) {
        this.fuecsDrivers = fuecsDrivers;
    }
}
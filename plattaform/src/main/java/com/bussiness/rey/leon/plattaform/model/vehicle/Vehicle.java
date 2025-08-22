package com.bussiness.rey.leon.plattaform.model.vehicle;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.thirdparty.*;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.Date;
import java.util.Set;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "vehicles")
public class Vehicle extends EntityMain {

    @Column(nullable = false, length = 20, unique = true)
    private String movil;

    @Column(nullable = false, length = 10, unique = true )
    private String plate;

    @Column(nullable = false, length = 20)
    private Integer mileage;

    @Column(nullable = false, length = 60)
    private String brand;

    @Column(nullable = false, length = 60)
    private String line;

    @Column(nullable = false, length = 6)
    private String model;

    @Column(nullable = false, length = 6)
    private String cylinder;

    @Column(nullable = false, length = 20)
    private String color;

    @Column(nullable = false, length = 30)
    private String service;

    @Column(nullable = false, length = 30)
    private String vehicleClass;

    @Column(nullable = false, length = 30)
    private String bodyType;

    @Column(nullable = false, length = 30)
    private String engineType;

    @Column(nullable = false, length = 3)
    private String passengers;

    @Column(nullable = false, length = 50)
    private String numberMotor;

    @Column(nullable = false, length = 50)
    private String numberChasis;

    @Column(nullable = false)
    private Date dateMileage;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "administrative_id", nullable = true)
    private Administrative administrative;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id", nullable = false)
    private Provider provider;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "driver_vehicle",
            joinColumns = @JoinColumn(name = "vehicle_id"),
            inverseJoinColumns = @JoinColumn(name = "driver_id")
    )
    private Set<Driver> vehiclesDrivers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id", nullable = true)
    private Contract contract;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("vehicle-documents")
    private Set<VehicleDocument> vehicleDocuments;

    public String getMovil() {
        return movil;
    }

    public void setMovil(String movil) {
        this.movil = movil;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getLine() {
        return line;
    }

    public void setLine(String line) {
        this.line = line;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCylinder() {
        return cylinder;
    }

    public void setCylinder(String cylinder) {
        this.cylinder = cylinder;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getVehicleClass() {
        return vehicleClass;
    }

    public void setVehicleClass(String vehicleClass) {
        this.vehicleClass = vehicleClass;
    }

    public String getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getPassengers() {
        return passengers;
    }

    public void setPassengers(String passengers) {
        this.passengers = passengers;
    }

    public String getNumberChasis() {
        return numberChasis;
    }

    public void setNumberChasis(String numberChasis) {
        this.numberChasis = numberChasis;
    }

    public String getNumberMotor() {
        return numberMotor;
    }

    public void setNumberMotor(String numberMotor) {
        this.numberMotor = numberMotor;
    }

    public Date getDateMileage() {
        return dateMileage;
    }

    public void setDateMileage(Date dateMileage) {
        this.dateMileage = dateMileage;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Set<Driver> getVehiclesDrivers() {
        return vehiclesDrivers;
    }

    public void setVehiclesDrivers(Set<Driver> vehiclesDrivers) {
        this.vehiclesDrivers = vehiclesDrivers;
    }

    public Administrative getAdministrative() {
        return administrative;
    }

    public void setAdministrative(Administrative administrative) {
        this.administrative = administrative;
    }

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public Set<VehicleDocument> getVehicleDocuments() {
        return vehicleDocuments;
    }

    public void setVehicleDocuments(Set<VehicleDocument> vehicleDocuments) {
        this.vehicleDocuments = vehicleDocuments;
    }
}
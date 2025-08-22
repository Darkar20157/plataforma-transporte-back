package com.bussiness.rey.leon.plattaform.dto.vehicle;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;

import java.util.Date;
import java.util.Set;

public class VehicleDetailResponse {

    private Long id;

    private Boolean state;

    private String movil;

    private String plate;

    private Integer mileage;

    private String brand;

    private String line;

    private String model;

    private String cylinder;

    private String color;

    private String service;

    private String vehicleClass;

    private String bodyType;

    private String engineType;

    private String passengers;

    private String numberMotor;

    private String numberChasis;

    private String internalNumber;

    private Date dateMileage;

    private OwnerRequest owner;

    private AdministrativeRequest administrative;

    private Set<DriverRequest> vehiclesDrivers;

    private Set<VehicleDocumentRequest> vehicleDocument;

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

    public String getNumberMotor() {
        return numberMotor;
    }

    public void setNumberMotor(String numberMotor) {
        this.numberMotor = numberMotor;
    }

    public String getNumberChasis() {
        return numberChasis;
    }

    public void setNumberChasis(String numberChasis) {
        this.numberChasis = numberChasis;
    }

    public String getInternalNumber() {
        return internalNumber;
    }

    public void setInternalNumber(String internalNumber) {
        this.internalNumber = internalNumber;
    }

    public Date getDateMileage() {
        return dateMileage;
    }

    public void setDateMileage(Date dateMileage) {
        this.dateMileage = dateMileage;
    }

    public OwnerRequest getOwner() {
        return owner;
    }

    public void setOwner(OwnerRequest owner) {
        this.owner = owner;
    }

    public AdministrativeRequest getAdministrative() {
        return administrative;
    }

    public void setAdministrative(AdministrativeRequest administrative) {
        this.administrative = administrative;
    }

    public Set<DriverRequest> getVehiclesDrivers() {
        return vehiclesDrivers;
    }

    public void setVehiclesDrivers(Set<DriverRequest> vehiclesDrivers) {
        this.vehiclesDrivers = vehiclesDrivers;
    }

    public Set<VehicleDocumentRequest> getVehicleDocument() {
        return vehicleDocument;
    }

    public void setVehicleDocument(Set<VehicleDocumentRequest> vehicleDocument) {
        this.vehicleDocument = vehicleDocument;
    }
}

package com.bussiness.rey.leon.plattaform.dto.vehicle;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderRequest;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.util.Set;

public class VehicleRequest {

    private Long id;

    private Boolean state;

    @NotNull
    @NotBlank(message = "Agregue un numero de movil para este vehiculo")
    private String movil;

    @NotNull
    @NotBlank(message = "Agregue una placa para este vehiculo")
    private String plate;

    @NotNull
    @NotBlank(message = "Agregue un kilometraje")
    private Integer mileage;

    @NotNull
    @NotBlank(message = "Agregue una marca")
    private String brand;

    @NotNull
    @NotBlank(message = "Agregue una linea referente a la marca del vehiculo")
    private String line;

    @NotNull
    @NotBlank(message = "Agregue un modelo")
    private String model;

    @NotNull
    @NotBlank(message = "Agregue un cilindraje")
    private String cylinder;

    @NotNull
    @NotBlank(message = "Agregue un color")
    private String color;

    @NotNull
    @NotBlank(message = "Agregue el tipo de servicio del vehiculo")
    private String service;

    @NotNull
    @NotBlank(message = "Agregue el tipo de vehiculo")
     private String vehicleClass;

    @NotNull
    @NotBlank(message = "Agregue el tipo de carroceria")
    private String bodyType;

    @NotNull
    @NotBlank(message = "Agregue el tipo de motor")
    private String engineType;

    @NotNull
    @NotBlank(message = "Agregue cuantos pasajeros pueden haber en el vehiculo")
    private String passengers;

    @NotNull
    @NotBlank(message = "Agregue el numero de motor")
    private String numberMotor;

    @NotNull
    @NotBlank(message = "Agregue el numero del chasis")
    private String numberChasis;

    @NotNull
    @NotBlank(message = "Agregue el numero interno del vehiculo")
    private String internalNumber;

    @NotNull
    @NotBlank(message = "Agregue la fecha del kilometraje")
    private Date dateMileage;

    @NotNull(message = "Tienes que asignarle un propietario")
    private OwnerRequest owner;

    private AdministrativeRequest administrative;

    private Set<DriverRequest> vehiclesDrivers;

    private ProviderRequest provider;

    private ContractRequest contract;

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

    public ProviderRequest getProvider() {
        return provider;
    }

    public void setProvider(ProviderRequest provider) {
        this.provider = provider;
    }

    public ContractRequest getContract() {
        return contract;
    }

    public void setContract(ContractRequest contract) {
        this.contract = contract;
    }

}

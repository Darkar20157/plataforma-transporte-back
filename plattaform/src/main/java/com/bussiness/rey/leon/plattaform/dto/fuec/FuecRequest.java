package com.bussiness.rey.leon.plattaform.dto.fuec;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class FuecRequest {

    private Long id;

    @Valid
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date registrationDate;

    @Valid
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date initialDate;

    @Valid
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Bogota")
    private Date endDate;

    @Valid
    @NotBlank(message = "El origen es obligatorio")
    private String origin;

    @Valid
    @NotBlank(message = "El destinación es obligatorio")
    private String destination;

    @Valid
    @NotBlank(message = "La ruta es obligatorio")
    private String route;

    @Valid
    @NotBlank(message = "La trayectoria es obligatorio no puedo ir vacia")
    private String trajectory;

    @Valid
    @NotNull(message = "Debes agregar un contrato para crear un Fuec")
    private ContractRef contract;

    @Valid
    @NotNull(message = "Debes agregar un vehiculo para crear un Fuec")
    private VehicleRef vehicle;

    public static class ContractRef {
        @NotNull(message = "El ID del contrato es obligatorio")
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    public static class VehicleRef {
        @NotNull(message = "El ID del vehiculo es obligatorio")
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public ContractRef getContract() {
        return contract;
    }

    public void setContract(ContractRef contract) {
        this.contract = contract;
    }

    public VehicleRef getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehicleRef vehicle) {
        this.vehicle = vehicle;
    }
}

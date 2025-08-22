package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = false)
public class DriverRequest {

    private Long id;

    private Boolean state;

    @Valid
    @NotNull(message = "Tienes que incluir todos los datos del conductor")
    private ThirdPartyRequest thirdPartyDriver;

    private Set<VehicleRequest> vehicles;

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

    public ThirdPartyRequest getThirdPartyDriver() {
        return thirdPartyDriver;
    }

    public void setThirdPartyDriver(ThirdPartyRequest thirdPartyDriver) {
        this.thirdPartyDriver = thirdPartyDriver;
    }

    public Set<VehicleRequest> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<VehicleRequest> vehicles) {
        this.vehicles = vehicles;
    }
}

package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = false)
public class OwnerRequest {

    private Long id;

    private Boolean state;

    @Valid
    @NotNull(message = "Incluye todos los datos del propietario")
    private ThirdPartyRequest thirdPartyOwner;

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

    public ThirdPartyRequest getThirdPartyOwner() {
        return thirdPartyOwner;
    }

    public void setThirdPartyOwner(ThirdPartyRequest thirdPartyOwner) {
        this.thirdPartyOwner = thirdPartyOwner;
    }

    public Set<VehicleRequest> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<VehicleRequest> vehicles) {
        this.vehicles = vehicles;
    }
}

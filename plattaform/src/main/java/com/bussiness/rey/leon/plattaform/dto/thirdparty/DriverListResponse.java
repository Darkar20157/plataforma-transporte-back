package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public class DriverListResponse {

    private Long id;

    private Boolean state;

    @Valid
    @NotNull(message = "Tienes que incluir todos los datos del conductor")
    private ThirdPartyListResponse thirdPartyDriver;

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

    public ThirdPartyListResponse getThirdPartyDriver() {
        return thirdPartyDriver;
    }

    public void setThirdPartyDriver(ThirdPartyListResponse thirdPartyDriver) {
        this.thirdPartyDriver = thirdPartyDriver;
    }
}

package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeProvider;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ProviderRequest {

    private Long id;

    private Boolean state;

    @Valid
    @NotNull(message = "El tipo de proveedor es obligatorio")
    private TypeProvider typeProvider;

    @Valid
    @NotNull(message = "Llena todos los campos obligatorios")
    private ThirdPartyRequest thirdPartyProvider;

    private Set<VehicleRequest> vehicleRequests;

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

    public TypeProvider getTypeProvider() {
        return typeProvider;
    }

    public void setTypeProvider(TypeProvider typeProvider) {
        this.typeProvider = typeProvider;
    }

    public ThirdPartyRequest getThirdPartyProvider() {
        return thirdPartyProvider;
    }

    public void setThirdPartyProvider(ThirdPartyRequest thirdPartyProvider) {
        this.thirdPartyProvider = thirdPartyProvider;
    }

    public Set<VehicleRequest> getVehicleRequests() {
        return vehicleRequests;
    }

    public void setVehicleRequests(Set<VehicleRequest> vehicleRequests) {
        this.vehicleRequests = vehicleRequests;
    }
}

package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeAdministrative;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = false)
public class AdministrativeRequest {

    private Long id;

    private Boolean state;

    @Valid
    @NotBlank
    private TypeAdministrative typeAdministrative;

    @Valid
    @NotNull(message = "Debes agregar los datos del tercero administrativo")
    private ThirdPartyRequest thirdPartyAdministrative;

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

    public TypeAdministrative getTypeAdministrative() {
        return typeAdministrative;
    }

    public void setTypeAdministrative(TypeAdministrative typeAdministrative) {
        this.typeAdministrative = typeAdministrative;
    }

    public ThirdPartyRequest getThirdPartyAdministrative() {
        return thirdPartyAdministrative;
    }

    public void setThirdPartyAdministrative(ThirdPartyRequest thirdPartyAdministrative) {
        this.thirdPartyAdministrative = thirdPartyAdministrative;
    }

    public Set<VehicleRequest> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<VehicleRequest> vehicles) {
        this.vehicles = vehicles;
    }
}

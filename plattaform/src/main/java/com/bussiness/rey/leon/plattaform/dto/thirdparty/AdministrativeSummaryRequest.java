package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeAdministrative;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AdministrativeSummaryRequest {

    private Long id;

    private Boolean state;

    private TypeAdministrative typeAdministrative;

    private ThirdPartyRequest thirdPartyAdministrative;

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
}

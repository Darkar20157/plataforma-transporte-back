package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeProvider;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class ProviderListResponse {

    private Long id;

    private Boolean state;

    private TypeProvider typeProvider;

    private ThirdPartyListResponse thirdPartyProvider;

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

    public ThirdPartyListResponse getThirdPartyProvider() {
        return thirdPartyProvider;
    }

    public void setThirdPartyProvider(ThirdPartyListResponse thirdPartyProvider) {
        this.thirdPartyProvider = thirdPartyProvider;
    }
}

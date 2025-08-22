package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class OwnerSummaryResponse {

    private Long id;

    private Boolean state;

    private ThirdPartyRequest thirdPartyOwner;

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
}

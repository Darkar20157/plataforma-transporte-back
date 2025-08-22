package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class DriverSummaryRequest {

    private Long id;

    private Boolean state;

    private ThirdPartyRequest thirdPartyDriver;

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
}

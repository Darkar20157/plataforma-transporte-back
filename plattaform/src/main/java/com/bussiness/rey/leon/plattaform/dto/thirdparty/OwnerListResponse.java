package com.bussiness.rey.leon.plattaform.dto.thirdparty;

public class OwnerListResponse {

    private Long id;

    private Boolean state;

    private ThirdPartyListResponse thirdPartyOwner;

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

    public ThirdPartyListResponse getThirdPartyOwner() {
        return thirdPartyOwner;
    }

    public void setThirdPartyOwner(ThirdPartyListResponse thirdPartyOwner) {
        this.thirdPartyOwner = thirdPartyOwner;
    }
}

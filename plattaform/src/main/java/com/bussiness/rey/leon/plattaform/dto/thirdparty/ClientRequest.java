package com.bussiness.rey.leon.plattaform.dto.thirdparty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ClientRequest {

    private Long id;

    @Valid
    private Boolean state;

    @Valid
    @NotBlank
    private String categorySector;

    @Valid
    @NotNull(message = "Debes agregar los datos del tercero administrativo")
    private ThirdPartyRequest thirdPartyClient;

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

    public String getCategorySector() {
        return categorySector;
    }

    public void setCategorySector(String categorySector) {
        this.categorySector = categorySector;
    }

    public ThirdPartyRequest getThirdPartyClient() {
        return thirdPartyClient;
    }

    public void setThirdPartyClient(ThirdPartyRequest thirdPartyClient) {
        this.thirdPartyClient = thirdPartyClient;
    }
}

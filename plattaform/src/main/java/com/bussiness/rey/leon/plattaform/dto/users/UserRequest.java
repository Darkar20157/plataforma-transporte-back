package com.bussiness.rey.leon.plattaform.dto.users;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.users.enums.Role;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequest {

    private Long id;

    @Valid
    private Boolean state;

    @Valid
    @NotBlank(message = "El nombre de usuario es obligatorio")
    private String username;

    private String passwordHash;

    @Valid
    @NotNull(message = "Se debe asignarle un role al usuario valido")
    private Role role;

    private String photoProfileUrl;

    @Valid
    @NotNull(message = "Faltan datos que son obligatorios, por favor llenar todos los datos")
    private ThirdPartyRequest thirdPartyUser;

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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getPhotoProfileUrl() {
        return photoProfileUrl;
    }

    public void setPhotoProfileUrl(String photoProfileUrl) {
        this.photoProfileUrl = photoProfileUrl;
    }

    public ThirdPartyRequest getThirdPartyUser() {
        return thirdPartyUser;
    }

    public void setThirdPartyUser(ThirdPartyRequest thirdPartyUser) {
        this.thirdPartyUser = thirdPartyUser;
    }
}

package com.bussiness.rey.leon.plattaform.model.users;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.users.enums.Role;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User extends EntityMain {

    @Column(length = 20, unique = true, nullable = false)
    private String username;

    @Column(length = 255, nullable = false)
    private String passwordHash;

    @Column
    private Role role;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    @JsonManagedReference("user-reference")
    private ThirdParty thirdPartyUser;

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

    public ThirdParty getThirdPartyUser() {
        return thirdPartyUser;
    }

    public void setThirdPartyUser(ThirdParty thirdPartyUser) {
        this.thirdPartyUser = thirdPartyUser;
    }
}
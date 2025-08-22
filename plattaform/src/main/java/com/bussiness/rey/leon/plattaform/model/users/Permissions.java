package com.bussiness.rey.leon.plattaform.model.users;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "permissions")
public class Permissions extends EntityMain {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String displayName;

    @Column(nullable = true)
    private String description;

    @Column(nullable = false)
    private String module;

    @Column(nullable = false)
    private String method;

    @Column(nullable = false)
    private String editable;

    @ManyToMany(mappedBy = "permissions")
    private Set<Roles> roles;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Roles> getRoles() {
        return roles;
    }

    public void setRoles(Set<Roles> roles) {
        this.roles = roles;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getEditable() {
        return editable;
    }

    public void setEditable(String editable) {
        this.editable = editable;
    }
}
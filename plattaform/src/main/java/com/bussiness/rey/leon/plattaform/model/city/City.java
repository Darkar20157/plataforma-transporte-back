package com.bussiness.rey.leon.plattaform.model.city;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.departament.Department;
import jakarta.persistence.*;

@Entity
@Table(name = "cities")
public class City extends EntityMain {

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 10)
    private String acronym;

    @Column(nullable = true, length = 60)
    private String description;

    @Column(nullable = true, length = 10)
    private String latitude;

    @Column(nullable = true, length = 10)
    private String longitude;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departament_id", nullable = false)
    private Department department;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAcronym() {
        return acronym;
    }

    public void setAcronym(String acronym) {
        this.acronym = acronym;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
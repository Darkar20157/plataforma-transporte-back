package com.bussiness.rey.leon.plattaform.model.departament;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.city.City;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "departments")
public class Department extends EntityMain {

    @Column(nullable = false, length = 5)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 10)
    private String acronym;

    @Column(nullable = false, length = 60)
    private String description;

    @Column(nullable = false, length = 10)
    private String latitude;

    @Column(nullable = false, length = 10)
    private String longitude;

    @OneToMany(mappedBy = "department")
    private Set<City> city;

    @OneToOne(mappedBy = "department")
    private ThirdParty thirdParty;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Set<City> getCity() {
        return city;
    }

    public void setCity(Set<City> city) {
        this.city = city;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAcronym() {
        return acronym;
    }

    public void setAcronym(String acronym) {
        this.acronym = acronym;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ThirdParty getThirdParty() {
        return thirdParty;
    }

    public void setThirdParty(ThirdParty thirdParty) {
        this.thirdParty = thirdParty;
    }
}
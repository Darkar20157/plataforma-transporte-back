package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.Date;
import java.util.Set;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "drivers")
public class Driver extends EntityMain {

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    @JsonManagedReference("driver-reference")
    private ThirdParty thirdPartyDriver;

    @ManyToMany(mappedBy = "vehiclesDrivers")
    @JsonBackReference("driver-vehicle-reference")
    private Set<Vehicle> vehicles;

    @ManyToMany(mappedBy = "fuecsDrivers")
    private Set<Fuec> fuecs;

    public ThirdParty getThirdPartyDriver() {
        return thirdPartyDriver;
    }

    public void setThirdPartyDriver(ThirdParty thirdPartyDriver) {
        this.thirdPartyDriver = thirdPartyDriver;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public Set<Fuec> getFuecs() {
        return fuecs;
    }

    public void setFuecs(Set<Fuec> fuecs) {
        this.fuecs = fuecs;
    }
}
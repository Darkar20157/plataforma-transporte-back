package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.Set;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "owners")
public class Owner extends EntityMain {

    @OneToOne(cascade = {CascadeType.PERSIST})
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    @JsonManagedReference("owner-reference")
    private ThirdParty thirdPartyOwner;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.REMOVE)
    @JsonBackReference("owner-vehicle-reference")
    private Set<Vehicle> vehicles;

    public ThirdParty getThirdPartyOwner() {
        return thirdPartyOwner;
    }

    public void setThirdPartyOwner(ThirdParty thirdPartyOwner) {
        this.thirdPartyOwner = thirdPartyOwner;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}
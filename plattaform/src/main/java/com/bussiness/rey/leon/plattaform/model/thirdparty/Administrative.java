package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeAdministrative;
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
@Table(name = "administrative")
public class Administrative extends EntityMain {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeAdministrative typeAdministrative;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    private ThirdParty thirdPartyAdministrative;

    @OneToMany(mappedBy = "administrative")
    @JsonBackReference("administrative-vehicle-reference")
    private Set<Vehicle> vehiclesSet;

    public TypeAdministrative getTypeAdministrative() {
        return typeAdministrative;
    }

    public void setTypeAdministrative(TypeAdministrative typeAdministrative) {
        this.typeAdministrative = typeAdministrative;
    }

    public ThirdParty getThirdPartyAdministrative() {
        return thirdPartyAdministrative;
    }

    public void setThirdPartyAdministrative(ThirdParty thirdPartyAdministrative) {
        this.thirdPartyAdministrative = thirdPartyAdministrative;
    }

    public Set<Vehicle> getVehiclesSet() {
        return vehiclesSet;
    }

    public void setVehiclesSet(Set<Vehicle> vehiclesSet) {
        this.vehiclesSet = vehiclesSet;
    }
}
package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.TypeProvider;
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
@Table(name = "providers")
public class Provider extends EntityMain {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeProvider typeProvider;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    private ThirdParty thirdPartyProvider;

    @OneToMany(mappedBy = "provider")
    @JsonBackReference("provider-vehicle-reference")
    private Set<Vehicle> vehiclesSet;

    public TypeProvider getTypeProvider() {
        return typeProvider;
    }

    public void setTypeProvider(TypeProvider typeProvider) {
        this.typeProvider = typeProvider;
    }

    public ThirdParty getThirdPartyProvider() {
        return thirdPartyProvider;
    }

    public void setThirdPartyProvider(ThirdParty thirdPartyProvider) {
        this.thirdPartyProvider = thirdPartyProvider;
    }

    public Set<Vehicle> getVehiclesSet() {
        return vehiclesSet;
    }

    public void setVehiclesSet(Set<Vehicle> vehiclesSet) {
        this.vehiclesSet = vehiclesSet;
    }
}
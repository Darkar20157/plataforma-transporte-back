package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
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
@Table(name = "clients")
public class Client extends EntityMain {

    private String categorySector;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "third_party_id", referencedColumnName = "id")
    @JsonManagedReference("client-reference")
    private ThirdParty thirdPartyClient;

    public String getCategorySector() {
        return categorySector;
    }

    public void setCategorySector(String categorySector) {
        this.categorySector = categorySector;
    }

    public ThirdParty getThirdPartyClient() {
        return thirdPartyClient;
    }

    public void setThirdPartyClient(ThirdParty thirdPartyClient) {
        this.thirdPartyClient = thirdPartyClient;
    }
}
package com.bussiness.rey.leon.plattaform.model.thirdparty;

import com.bussiness.rey.leon.plattaform.model.EntityMain;
import com.bussiness.rey.leon.plattaform.model.departament.Department;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;

import java.util.Set;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "third_parties",
        uniqueConstraints = {
            @UniqueConstraint(columnNames = { "typeDocument", "documentNro" })
        }
        )
public class ThirdParty extends EntityMain {

    @Column(nullable = false)
    private String typeDocument;

    @Column(nullable = false)
    private String documentNro;

    @Column(nullable = true)
    private Integer verificationDigit;

    @Column(nullable = true)
    private String firstName;

    @Column(nullable = true)
    private String secondName;

    @Column(nullable = true)
    private String lastName;

    @Column(nullable = true)
    private String secondLastName;

    @Column(nullable = true)
    private String businessName;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToOne(mappedBy = "thirdPartyUser", fetch = FetchType.LAZY)
    private User user;

    @OneToOne(mappedBy = "thirdPartyOwner", fetch = FetchType.LAZY)
    private Owner owner;

    @OneToOne(mappedBy = "thirdPartyAdministrative", fetch = FetchType.LAZY)
    private Administrative administrative;

    @OneToOne(mappedBy = "thirdPartyDriver", fetch = FetchType.LAZY)
    private Driver driver;

    @OneToOne(mappedBy = "thirdPartyClient", fetch = FetchType.LAZY)
    private Client client;

    @OneToOne(mappedBy = "thirdPartyProvider", fetch = FetchType.LAZY)
    private Provider provider;

    @OneToMany(mappedBy = "thirdParty", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("third-party-documents")
    private Set<ThirdPartyDocument> thirdPartyDocument;

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getDocumentNro() {
        return documentNro;
    }

    public void setDocumentNro(String documentNro) {
        this.documentNro = documentNro;
    }

    public Integer getVerificationDigit() {
        return verificationDigit;
    }

    public void setVerificationDigit(Integer verificationDigit) {
        this.verificationDigit = verificationDigit;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Administrative getAdministrative() {
        return administrative;
    }

    public void setAdministrative(Administrative administrative) {
        this.administrative = administrative;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Set<ThirdPartyDocument> getThirdPartyDocument() {
        return thirdPartyDocument;
    }

    public void setThirdPartyDocument(Set<ThirdPartyDocument> thirdPartyDocument) {
        this.thirdPartyDocument = thirdPartyDocument;
    }
}
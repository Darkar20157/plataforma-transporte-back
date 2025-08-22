package com.bussiness.rey.leon.plattaform.model;

import jakarta.persistence.*;

import java.util.Date;

@MappedSuperclass
public class EntityMain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Column(nullable = false, name = "create_date")
    protected Date createDate;


    @Column(nullable = false, name = "update_date")
    protected Date updateDate;

    @Column(nullable = false, name = "state")
    protected Boolean state;

    @PrePersist
    protected void onCreate() {
        this.createDate = new Date();
        this.updateDate = new Date();
        if (this.state == null) {
            this.state = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updateDate = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }
}

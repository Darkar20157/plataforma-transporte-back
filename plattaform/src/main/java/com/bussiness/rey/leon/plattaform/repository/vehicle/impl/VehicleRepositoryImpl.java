package com.bussiness.rey.leon.plattaform.repository.vehicle.impl;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.repository.vehicle.custom.VehicleRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.Collections;
import java.util.List;

public class VehicleRepositoryImpl implements VehicleRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<VehicleMinimalResponse> getListVehicle() {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<VehicleMinimalResponse> cq = cb.createQuery(VehicleMinimalResponse.class);
            Root<Vehicle> root = cq.from(Vehicle.class);

            cq.select(cb.construct(
                    VehicleMinimalResponse.class,
                    root.get("id"),
                    root.get("plate"),
                    root.get("brand"),
                    root.get("model")
            ));

            return entityManager.createQuery(cq).getResultList();
        }catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        }
    }
}

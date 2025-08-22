package com.bussiness.rey.leon.plattaform.repository.vehicle.impl;

import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.bussiness.rey.leon.plattaform.repository.vehicle.custom.VehicleDocumentRepositoryCustom;
import com.bussiness.rey.leon.plattaform.utils.Strings;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class VehicleDocumentRepositoryImpl implements VehicleDocumentRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public VehicleDocument getByVehicleDocumentType(VehicleDocumentType vehicleDocumentType, String path) {

        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<VehicleDocument> cq = cb.createQuery(VehicleDocument.class);
            Root<VehicleDocument> root = cq.from(VehicleDocument.class);
            List<Predicate> predicates = new ArrayList<>();
            if (vehicleDocumentType != null){
                predicates.add(cb.equal(root.get("vehicleDocumentType"), vehicleDocumentType));
            }

            if (!Strings.isNotBlank(path) || !Strings.isNull(path)) {
                predicates.add(cb.equal(root.get("url"), path));
            }

            cq.where(cb.and(predicates.toArray(new Predicate[0])));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (Exception ex) {
            return null;
        }
    }
}

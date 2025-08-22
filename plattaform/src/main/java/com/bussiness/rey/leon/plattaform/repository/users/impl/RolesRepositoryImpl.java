package com.bussiness.rey.leon.plattaform.repository.users.impl;

import com.bussiness.rey.leon.plattaform.model.users.Roles;
import com.bussiness.rey.leon.plattaform.repository.roles.custom.RolesRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class RolesRepositoryImpl implements RolesRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Roles findRolesByUsername(String typeRole) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Roles> cq = cb.createQuery(Roles.class);
            Root<Roles> root = cq.from(Roles.class);

            Predicate predicateTypeRole = cb.equal(root.get("name"), typeRole);
            cq.where(cb.and(predicateTypeRole));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (Exception ex) {
            return null;
        }
    }
}

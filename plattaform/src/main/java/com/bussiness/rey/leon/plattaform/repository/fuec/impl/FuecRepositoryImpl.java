package com.bussiness.rey.leon.plattaform.repository.fuec.impl;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.repository.fuec.custom.FuecRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class FuecRepositoryImpl implements FuecRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;
    
    @Override
    public Fuec getLastFuecByContract(Long contractId) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Fuec> cq = cb.createQuery(Fuec.class);
            Root<Fuec> root = cq.from(Fuec.class);

            cq.select(root)
                    .where(cb.equal(root.get("contract").get("id"), contractId))
                    .orderBy(cb.desc(root.get("createDate")));

            return this.entityManager.createQuery(cq)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (RuntimeException ex) {
            throw new RuntimeException("Error obteniendo el último contrato", ex);
        }
    }

    @Override
    public Fuec getFuecByCod(String fuecCod) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Fuec> cq = cb.createQuery(Fuec.class);
            Root<Fuec> root = cq.from(Fuec.class);

            cq.select(root).where(cb.equal(root.get("fuecCodComplete"), fuecCod));
            return this.entityManager.createQuery(cq)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (RuntimeException ex) {
            throw new RuntimeException("Error obteniendo el último contrato", ex);
        }
    }


}

package com.bussiness.rey.leon.plattaform.repository.contract.impl;

import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.repository.contract.custom.ContractRepositoryCustom;
import com.bussiness.rey.leon.plattaform.utils.Strings;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class ContractRepositoryImpl implements ContractRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;
    
    @Override
    public List<Contract> getByContractNro(String contractNumber) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Contract> cq = cb.createQuery(Contract.class);
            Root<Contract> root = cq.from(Contract.class);
            List<Predicate> predicates = new ArrayList<>();
            if (!Strings.isNull(contractNumber) || !Strings.isNotBlank(contractNumber)) {
                predicates.add(cb.equal(root.get("contractNro"), contractNumber));
            }

            cq.where(cb.or(predicates.toArray(new Predicate[0])));
            List<Contract> contractList = this.entityManager.createQuery(cq).getResultList();
            if (contractList == null || contractList.isEmpty()) {
                throw new NoResultException("No se encontraron contractos con ese número");
            }
            return contractList ;
        }catch (NoResultException  e) {
            return new ArrayList<>();
        }catch (RuntimeException  ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public Contract getContractsByClient(Long clientId) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Contract> cq = cb.createQuery(Contract.class);
            Root<Contract> root = cq.from(Contract.class);

            cq.select(root)
                    .where(cb.equal(root.get("client").get("id"), clientId))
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

    public Contract getLastContract() {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Contract> cq = cb.createQuery(Contract.class);
            Root<Contract> root = cq.from(Contract.class);
            cq.select(root)
                    .orderBy(cb.desc(root.get("id")));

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

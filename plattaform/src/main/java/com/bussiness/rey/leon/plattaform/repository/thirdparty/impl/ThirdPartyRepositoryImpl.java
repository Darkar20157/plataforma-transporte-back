package com.bussiness.rey.leon.plattaform.repository.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.ThirdPartyRepositoryCustom;
import com.bussiness.rey.leon.plattaform.utils.Strings;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ThirdPartyRepositoryImpl implements ThirdPartyRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public Optional<Owner> findThirdPartyParam(String documentNro, String email) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<Owner> cq = cb.createQuery(Owner.class);
            Root<Owner> root = cq.from(Owner.class);
            List<Predicate> predicates = new ArrayList<>();
            if (!Strings.isNotBlank(documentNro) || !Strings.isNull(documentNro)) {
                predicates.add(cb.equal(root.get("documentNro"), documentNro));
            }
            if (!Strings.isNotBlank(email) || !Strings.isNull(email)){
                predicates.add(cb.equal(root.get("email"), email));
            }
            if(predicates.isEmpty()) {
                throw new IllegalArgumentException("Field email or documentNro required ");
            }

            cq.where(cb.or(predicates.toArray(new Predicate[0])));
            return Optional.of(this.entityManager.createQuery(cq).getSingleResult());
        }catch (Exception ex) {
            return Optional.empty();
        }
    }

    @Override
    public ThirdParty findThirdPartyDocumentNro(String typeDocument, String documentNro) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<ThirdParty> cq = cb.createQuery(ThirdParty.class);
            Root<ThirdParty> root = cq.from(ThirdParty.class);
            List<Predicate> predicates = new ArrayList<>();
            if (!Strings.isNotBlank(typeDocument) || !Strings.isNull(typeDocument)) {
                predicates.add(cb.equal(root.get("typeDocument"), typeDocument));
            }
            if (!Strings.isNotBlank(documentNro) || !Strings.isNull(documentNro)) {
                predicates.add(cb.equal(root.get("documentNro"), documentNro));
            }
            if(predicates.isEmpty()) {
                throw new IllegalArgumentException("Field documentNro required ");
            }
            cq.where(cb.and(predicates.toArray(new Predicate[0])));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (NoResultException nullEx) {
            return null;
        }catch (Exception ex) {
            throw ex;
        }
    }

    public ThirdParty findThirdPartyEmail(String email) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<ThirdParty> cq = cb.createQuery(ThirdParty.class);
            Root<ThirdParty> root = cq.from(ThirdParty.class);
            List<Predicate> predicates = new ArrayList<>();
            if (!Strings.isNotBlank(email) || !Strings.isNull(email)){
                predicates.add(cb.equal(root.get("email"), email));
            }
            if(predicates.isEmpty()) {
                throw new IllegalArgumentException("Field email required ");
            }
            cq.where(cb.or(predicates.toArray(new Predicate[0])));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (Exception ex) {
            return null;
        }
    }

    @Override
    public List<ThirdPartyMinimalResponse> getListByTypeThirdParty(String typeThirdParty, String category) {
        try {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<ThirdPartyMinimalResponse> query = cb.createQuery(ThirdPartyMinimalResponse.class);
            Root<ThirdParty> root = query.from(ThirdParty.class);
            Join<Object, Object> join = root.join(typeThirdParty, JoinType.INNER);

            // Construcción de la selección
            query.select(cb.construct(
                    ThirdPartyMinimalResponse.class,
                    join.get("id"),
                    root.get("documentNro"),
                    root.get("firstName"),
                    root.get("secondName"),
                    root.get("lastName"),
                    root.get("businessName")
            ));

            // Construcción dinámica del WHERE
            List<Predicate> predicates = new ArrayList<>();

            if (category != null && !category.isEmpty() && typeThirdParty.equals("administrative")) {
                predicates.add(cb.equal(root.get("administrative").get("typeAdministrative"), category));
            }

            if (category != null && !category.isEmpty() && typeThirdParty.equals("provider")) {
                predicates.add(cb.or(
                        cb.equal(root.get("provider").get("typeProvider"), category),
                        cb.equal(root.get("provider").get("typeProvider"), "AFFILIATE")
                ));
            }
            // Aplica los predicados si existen
            if (!predicates.isEmpty()) {
                query.where(cb.and(predicates.toArray(new Predicate[0])));
            }

            return entityManager.createQuery(query).getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        }
    }

}

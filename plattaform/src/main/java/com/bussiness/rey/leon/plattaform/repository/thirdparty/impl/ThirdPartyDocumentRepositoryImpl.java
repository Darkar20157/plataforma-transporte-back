package com.bussiness.rey.leon.plattaform.repository.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.ThirdPartyDocumentRepositoryCustom;
import com.bussiness.rey.leon.plattaform.utils.Strings;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ThirdPartyDocumentRepositoryImpl implements ThirdPartyDocumentRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;
    
    @Override
    public ThirdPartyDocument getByDocumentType(DocumentType documentType, String path) {
        
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<ThirdPartyDocument> cq = cb.createQuery(ThirdPartyDocument.class);
            Root<ThirdPartyDocument> root = cq.from(ThirdPartyDocument.class);
            List<Predicate> predicates = new ArrayList<>();
            if (documentType != null){
                predicates.add(cb.equal(root.get("documentType"), documentType));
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

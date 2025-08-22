package com.bussiness.rey.leon.plattaform.repository.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.OwnerRepositoryCustom;
import com.bussiness.rey.leon.plattaform.utils.Strings;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class OwnerRepositoryImpl implements OwnerRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;

}

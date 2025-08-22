package com.bussiness.rey.leon.plattaform.repository.users.impl;

import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.repository.users.custom.UserRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class UsersRepositoryImpl implements UserRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public User findUserByUsername(String username) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<User> cq = cb.createQuery(User.class);
            Root<User> root = cq.from(User.class);

            Predicate predicateUsername = cb.equal(root.get("username"), username);
            cq.where(cb.and(predicateUsername));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (Exception ex) {
            return null;
        }
    }

    @Override
    public User findUsersByEmail(String email) {
        try {
            CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
            CriteriaQuery<User> cq = cb.createQuery(User.class);
            Root<User> root = cq.from(User.class);

            Predicate predicateEmail = cb.equal(root.get("email"), email);
            cq.where(cb.and(predicateEmail));
            return this.entityManager.createQuery(cq).getSingleResult();
        }catch (Exception ex) {
            return null;
        }
    }

}

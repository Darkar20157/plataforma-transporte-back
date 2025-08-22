package com.bussiness.rey.leon.plattaform.specification.user;

import com.bussiness.rey.leon.plattaform.model.users.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    public static Specification<User> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(

                    cb.like(cb.lower(root.get("username")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyUser").get("address")), likePattern)
            );
        });
    }
}

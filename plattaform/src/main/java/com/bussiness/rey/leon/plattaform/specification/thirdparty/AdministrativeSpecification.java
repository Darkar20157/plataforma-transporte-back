package com.bussiness.rey.leon.plattaform.specification.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import org.springframework.data.jpa.domain.Specification;

public class AdministrativeSpecification {

    public static Specification<Administrative> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyAdministrative").get("address")), likePattern)
            );
        });
    }
}

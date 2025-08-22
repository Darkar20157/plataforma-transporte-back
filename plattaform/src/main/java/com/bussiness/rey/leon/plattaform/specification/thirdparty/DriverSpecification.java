package com.bussiness.rey.leon.plattaform.specification.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import org.springframework.data.jpa.domain.Specification;

public class DriverSpecification {

    public static Specification<Driver> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyDriver").get("address")), likePattern)
            );
        });
    }
}

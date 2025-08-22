package com.bussiness.rey.leon.plattaform.specification.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import org.springframework.data.jpa.domain.Specification;

public class OwnerSpecification {

    public static Specification<Owner> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyOwner").get("address")), likePattern)
            );
        });
    }
}

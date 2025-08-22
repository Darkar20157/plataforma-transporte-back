package com.bussiness.rey.leon.plattaform.specification.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import org.springframework.data.jpa.domain.Specification;

public class ProviderSpecification {
    
    public static Specification<Provider> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyProvider").get("address")), likePattern)
            );
        });
    }
}

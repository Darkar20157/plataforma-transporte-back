package com.bussiness.rey.leon.plattaform.specification.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import org.springframework.data.jpa.domain.Specification;

public class ClientSpecification {

    public static Specification<Client> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("thirdPartyClient").get("documentNro")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("phone")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("email")), likePattern),
                    cb.like(cb.lower(root.get("thirdPartyClient").get("address")), likePattern)
            );
        });
    }
}

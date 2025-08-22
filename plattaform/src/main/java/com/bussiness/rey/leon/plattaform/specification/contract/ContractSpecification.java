package com.bussiness.rey.leon.plattaform.specification.contract;

import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import org.springframework.data.jpa.domain.Specification;

public class ContractSpecification {

    public static Specification<Contract> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("contractNro")), likePattern),
                    cb.like(cb.lower(root.get("internalNumberContract")), likePattern),
                    cb.like(
                            cb.lower(cb.function("TO_CHAR", String.class, root.get("initialDate"), cb.literal("YYYY-MM-DD HH24:MI:SS"))),
                            likePattern
                    ),
                    cb.like(
                            cb.lower(cb.function("TO_CHAR", String.class, root.get("endDate"), cb.literal("YYYY-MM-DD HH24:MI:SS"))),
                            likePattern
                    ),
                    cb.like(cb.lower(root.get("objectContract")), likePattern),
                    cb.like(cb.lower(root.get("client").get("thirdPartyClient").get("businessName")), likePattern),
                    cb.like(cb.lower(root.get("client").get("thirdPartyClient").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("client").get("thirdPartyClient").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("client").get("thirdPartyClient").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("client").get("thirdPartyClient").get("secondLastName")), likePattern),
                    cb.like(cb.lower(root.get("administrative").get("thirdPartyAdministrative").get("businessName")), likePattern),
                    cb.like(cb.lower(root.get("administrative").get("thirdPartyAdministrative").get("firstName")), likePattern),
                    cb.like(cb.lower(root.get("administrative").get("thirdPartyAdministrative").get("secondName")), likePattern),
                    cb.like(cb.lower(root.get("administrative").get("thirdPartyAdministrative").get("lastName")), likePattern),
                    cb.like(cb.lower(root.get("administrative").get("thirdPartyAdministrative").get("secondLastName")), likePattern)
            );
        });
    }
}

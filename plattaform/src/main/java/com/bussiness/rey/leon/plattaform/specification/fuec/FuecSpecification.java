package com.bussiness.rey.leon.plattaform.specification.fuec;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import org.springframework.data.jpa.domain.Specification;

public class FuecSpecification {

    public static Specification<Fuec> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("fuecCodComplete")), likePattern),
                    cb.like(cb.lower(root.get("fuecExtractNro")), likePattern),
                    cb.like(
                            cb.lower(cb.function("TO_CHAR", String.class, root.get("initialDate"), cb.literal("YYYY-MM-DD HH24:MI:SS"))),
                            likePattern
                    ),
                    cb.like(
                            cb.lower(cb.function("TO_CHAR", String.class, root.get("endDate"), cb.literal("YYYY-MM-DD HH24:MI:SS"))),
                            likePattern
                    ),
                    cb.like(cb.lower(root.get("origin")), likePattern),
                    cb.like(cb.lower(root.get("destination")), likePattern),
                    cb.like(cb.lower(root.get("route")), likePattern),
                    cb.like(cb.lower(root.get("trajectory")), likePattern),
                    cb.like(cb.lower(root.get("contract").get("contractNro")), likePattern),
                    cb.like(cb.lower(root.get("vehicle").get("plate")), likePattern)
            );
        });
    }
}

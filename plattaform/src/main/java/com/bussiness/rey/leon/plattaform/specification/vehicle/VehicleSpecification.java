package com.bussiness.rey.leon.plattaform.specification.vehicle;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import org.springframework.data.jpa.domain.Specification;

public class VehicleSpecification {

    public static Specification<Vehicle> containsTextInAttributes(String text) {
        return ((root, query, cb) -> {
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("movil")), likePattern),
                    cb.like(cb.lower(root.get("plate")), likePattern),
                    cb.like(cb.lower(cb.concat(root.get("mileage").as(String.class), "")), likePattern),
                    cb.like(cb.lower(root.get("brand")), likePattern),
                    cb.like(cb.lower(root.get("line")), likePattern),
                    cb.like(cb.lower(root.get("model")), likePattern),
                    cb.like(cb.lower(root.get("cylinder")), likePattern),
                    cb.like(cb.lower(root.get("color")), likePattern),
                    cb.like(cb.lower(root.get("service")), likePattern),
                    cb.like(cb.lower(root.get("vehicleClass")), likePattern),
                    cb.like(cb.lower(root.get("bodyType")), likePattern),
                    cb.like(cb.lower(root.get("engineType")), likePattern),
                    cb.like(cb.lower(root.get("passengers")), likePattern),
                    cb.like(cb.lower(root.get("numberMotor")), likePattern),
                    cb.like(cb.lower(root.get("numberChasis")), likePattern),
                    cb.like(cb.lower(cb.concat(root.get("dateMileage").as(String.class), "")), likePattern)
            );
        });
    }
}

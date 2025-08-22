package com.bussiness.rey.leon.plattaform.service.vehicle;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleListResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface VehicleService {
    Page<VehicleListResponse> getAll(Pageable pageable, String searchText);

    Vehicle getById(Long id);

    List<VehicleMinimalResponse> getAllList();

    Vehicle create(VehicleRequest request);

    Vehicle update(Long id, VehicleRequest request);

    void delete(Long id);
}
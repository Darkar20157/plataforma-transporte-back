package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DriverService {
    Page<DriverListResponse> getAll(Pageable pageable, String searchText);

    Driver getById(Long id);

    Driver create(DriverRequest request);

    Driver update(Long id, DriverRequest request);

    void delete(Long id);
}
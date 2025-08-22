package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AdministrativeService {
    Page<AdministrativeListResponse> getAll(Pageable pageable, String searchText);

    Administrative getById(Long id);

    Administrative create(AdministrativeRequest request);

    Administrative update(Long id, AdministrativeRequest request);

    void delete(Long id);
}
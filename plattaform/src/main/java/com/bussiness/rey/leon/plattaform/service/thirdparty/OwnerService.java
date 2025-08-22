package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OwnerService {
    Page<OwnerListResponse> getAll(Pageable pageable, String searchText);

    Owner getById(Long id);

    Owner create(OwnerRequest request);

    Owner update(Long id, OwnerRequest request);

    void delete(Long id);
}
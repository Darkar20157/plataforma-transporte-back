package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProviderService {
    Page<ProviderListResponse> getAll(Pageable pageable, String searchText);

    Provider getById(Long id);

    Provider create(ProviderRequest request);

    Provider update(Long id, ProviderRequest request);

    void delete(Long id);
}
package com.bussiness.rey.leon.plattaform.service.fuec;

import com.bussiness.rey.leon.plattaform.dto.fuec.FuecDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecListResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecRequest;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FuecService {
    Page<FuecListResponse> getAll(Pageable pageable, String searchText);

    FuecDetailResponse getById(Long id);

    Fuec findEntityById(Long id);

    Fuec getFuecByCod(String fuecCod);

    Fuec create(FuecRequest request);

    Fuec update(Long id, FuecRequest request);

    void delete(Long id);
}
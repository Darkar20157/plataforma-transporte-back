package com.bussiness.rey.leon.plattaform.service.contract;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractListResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ContractService {
    Page<ContractListResponse> getAll(Pageable pageable, String searchText);

    Contract findEntityById(Long id);

    ContractDetailResponse getById(Long id);

    List<Contract> getAllList();

    Contract create(ContractRequest request);

    Contract update(Long id, ContractRequest request);

    void delete(Long id);
}
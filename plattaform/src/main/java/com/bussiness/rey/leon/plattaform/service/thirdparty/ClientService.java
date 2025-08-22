package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClientService {
    Page<ClientListResponse> getAll(Pageable pageable, String searchText);

    Client getById(Long id);

    Client create(ClientRequest request);

    Client update(Long id, ClientRequest request);

    void delete(Long id);
}
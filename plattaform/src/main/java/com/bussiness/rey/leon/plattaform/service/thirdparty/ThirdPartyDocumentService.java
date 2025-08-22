package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;

import java.util.List;

public interface ThirdPartyDocumentService {
    List<ThirdPartyDocument> getAll();

    ThirdPartyDocument getById(Long id);

    ThirdPartyDocument getByDocumentType(DocumentType documentType, String path);

    ThirdPartyDocument create(ThirdPartyDocument request);

    ThirdPartyDocument update(Long id, ThirdPartyDocument request);

    void delete(Long id);
}
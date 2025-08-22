package com.bussiness.rey.leon.plattaform.repository.thirdparty.custom;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThirdPartyDocumentRepositoryCustom  {

    ThirdPartyDocument getByDocumentType(DocumentType documentType, String path);
}

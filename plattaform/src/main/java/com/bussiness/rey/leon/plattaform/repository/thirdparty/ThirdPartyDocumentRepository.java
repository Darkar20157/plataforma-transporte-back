package com.bussiness.rey.leon.plattaform.repository.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.ThirdPartyDocumentRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThirdPartyDocumentRepository extends JpaRepository<ThirdPartyDocument, Long>, ThirdPartyDocumentRepositoryCustom {
    // Puedes agregar métodos personalizados aquí si es necesario
}

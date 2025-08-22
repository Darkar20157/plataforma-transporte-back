package com.bussiness.rey.leon.plattaform.repository.thirdparty.custom;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;

import java.util.List;
import java.util.Optional;

public interface ThirdPartyRepositoryCustom {

    Optional<Owner> findThirdPartyParam(String documentNro, String email);

    ThirdParty findThirdPartyDocumentNro(String typeDocument, String documentNro);

    List<ThirdPartyMinimalResponse> getListByTypeThirdParty(String typeThirdParty, String category);

    public ThirdParty findThirdPartyEmail(String email);
}

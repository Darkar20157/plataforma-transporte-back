package com.bussiness.rey.leon.plattaform.service.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;

import java.util.List;

public interface ThirdPartyService {
    List<ThirdParty> getAll();

    ThirdParty getById(Long id);

    ThirdParty getByDocumentNro(String typeDocument, String documentNro);

    List<ThirdPartyMinimalResponse> getListByTypeThirdParty(String typeThirdParty, String category);

    ThirdParty getByEmail(String email);

    ThirdParty create(ThirdParty request);

    ThirdParty update(Long id, ThirdParty request);

    void delete(Long id);
}
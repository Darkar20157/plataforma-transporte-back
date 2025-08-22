package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyMinimalResponse;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.ThirdPartyRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThirdPartyServiceImpl implements ThirdPartyService {

    private final ThirdPartyRepository thirdpartyRepository;

    public ThirdPartyServiceImpl(ThirdPartyRepository thirdpartyRepository) {
        this.thirdpartyRepository = thirdpartyRepository;
    }

    public List<ThirdParty> getAll() {
        return thirdpartyRepository.findAll();
    }

    public ThirdParty getById(Long id) {
        return thirdpartyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ThirdParty not found with id: " + id));
    }

    @Override
    public ThirdParty getByDocumentNro(String typeDocument, String documentNro) {
        return this.thirdpartyRepository.findThirdPartyDocumentNro(typeDocument, documentNro);
    }

    @Override
    public List<ThirdPartyMinimalResponse> getListByTypeThirdParty(String typeThirdParty, String category) {
        List<ThirdPartyMinimalResponse> thirdPartyList = this.thirdpartyRepository.getListByTypeThirdParty(typeThirdParty, category);
        return thirdPartyList;
    }


    @Override
    public ThirdParty getByEmail(String email) {
        return this.thirdpartyRepository.findThirdPartyEmail(email);
    }


    public ThirdParty create(ThirdParty request) {
        return thirdpartyRepository.save(request);
    }

    public ThirdParty update(Long id, ThirdParty request) {
        ThirdParty existing = getById(id);
        // TODO: Actualizar los campos del objeto existente con los de request
        return thirdpartyRepository.save(existing);
    }

    public void delete(Long id) {
        thirdpartyRepository.deleteById(id);
    }
}
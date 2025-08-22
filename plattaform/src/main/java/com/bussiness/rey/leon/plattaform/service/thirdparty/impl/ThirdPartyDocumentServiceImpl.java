package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.ThirdPartyDocumentRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyDocumentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThirdPartyDocumentServiceImpl implements ThirdPartyDocumentService {

    private final ThirdPartyDocumentRepository thirdpartyRepository;

    public ThirdPartyDocumentServiceImpl(ThirdPartyDocumentRepository thirdpartyRepository) {
        this.thirdpartyRepository = thirdpartyRepository;
    }

    public List<ThirdPartyDocument> getAll() {
        return thirdpartyRepository.findAll();
    }

    public ThirdPartyDocument getById(Long id) {
        return thirdpartyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ThirdPartyDocument not found with id: " + id));
    }

    public ThirdPartyDocument getByDocumentType(DocumentType documentType, String path) {
        return this.thirdpartyRepository.getByDocumentType(documentType, path);
    }

    public ThirdPartyDocument create(ThirdPartyDocument request) {
        return thirdpartyRepository.save(request);
    }

    public ThirdPartyDocument update(Long id, ThirdPartyDocument request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        return thirdpartyRepository.save(request);
    }

    public void delete(Long id) {
        thirdpartyRepository.deleteById(id);
    }
}
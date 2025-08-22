package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ProviderMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.ProviderRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ProviderService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.ProviderSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;
    private final ThirdPartyService thirdPartyService;
    private final ProviderMapper providerMapper;
    private final ThirdPartyMapper thirdPartyMapper;

    public ProviderServiceImpl(ProviderRepository providerRepository, ThirdPartyService thirdPartyService, ProviderMapper providerMapper, ThirdPartyMapper thirdPartyMapper) {
        this.providerRepository = providerRepository;
        this.thirdPartyService = thirdPartyService;
        this.providerMapper = providerMapper;
        this.thirdPartyMapper = thirdPartyMapper;
    }

    public Page<ProviderListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Provider> providerPage;
        try{
            if (Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                providerPage = this.providerRepository.findAll(pageable);
            }else{
                Specification<Provider> providerSpecification = ProviderSpecification.containsTextInAttributes(searchText);
                providerPage = this.providerRepository.findAll(providerSpecification, pageable);
            }
            return providerPage.map(providerMapper::toResponseList);
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los clientes: "+ex.getMessage(), ex);
        }
    }

    public Provider getById(Long id) {
        // TODO: Consulta por ID
        return this.providerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Provider not found with id: " + id));
    }

    public Provider create(ProviderRequest request) {
        // TODO: Crea un objeto nuevo
        ThirdParty existing = null;
        try {
            if(request.getThirdPartyProvider().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyProvider().getTypeDocument(), request.getThirdPartyProvider().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyProvider().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyProvider().getId());
                request.setThirdPartyProvider(this.thirdPartyMapper.toRequest(existing));
            }
            Provider provider = this.providerMapper.toEntity(request);
            if (existing != null && request.getThirdPartyProvider().getId() != 0) {
                provider.setThirdPartyProvider(existing);
            }else{
                provider.getThirdPartyProvider().setId(null);
            }
            return this.providerRepository.save(provider);
        }catch (Exception e) {
            throw new RuntimeException("Error creating provider error:", e);
        }
    }

    public Provider update(Long id, ProviderRequest request) {
        //TODO: Consultar que este documento no exista para evitar duplicidad y errores por el JPA UNIQUE
        try {
            Provider existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Provider not found");
            }
            this.providerMapper.update(existing, request);
            return this.providerRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Provider not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid provider data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating provider error: "+e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        try {
            Provider provider = this.getById(id);
            if (provider == null) {
                throw new IllegalArgumentException("Provider not found");
            }
            ThirdParty thirdParty = this.thirdPartyService.getById(provider.getThirdPartyProvider().getId());
            if (thirdParty != null) {
                //Rompe la relacion desde thirdParty
                thirdParty.setAdministrative(null);
                this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                provider.setThirdPartyProvider(null);
                ProviderRequest providerRequest = this.providerMapper.toRequest(provider);
                this.update(id, providerRequest);
            }
            this.providerRepository.delete(provider);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting provider error: "+e.getMessage(), e);
        }
    }
}
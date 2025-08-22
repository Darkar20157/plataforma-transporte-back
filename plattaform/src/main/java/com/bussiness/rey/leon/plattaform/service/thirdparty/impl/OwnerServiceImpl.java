package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.OwnerMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.OwnerRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.OwnerService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.OwnerSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;
    private final ThirdPartyService thirdPartyService;
    private final OwnerMapper ownerMapper;
    private final ThirdPartyMapper thirdPartyMapper;

    public OwnerServiceImpl(OwnerRepository ownerRepository, ThirdPartyService thirdPartyService, OwnerMapper ownerMapper, ThirdPartyMapper thirdPartyMapper) {
        this.ownerRepository = ownerRepository;
        this.thirdPartyService = thirdPartyService;
        this.ownerMapper = ownerMapper;
        this.thirdPartyMapper = thirdPartyMapper;
    }

    public Page<OwnerListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Owner> ownerPage;
        try {
            if(Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                ownerPage = this.ownerRepository.findAll(pageable);
            }else{
                Specification<Owner> ownerSpecification = OwnerSpecification.containsTextInAttributes(searchText);
                ownerPage = this.ownerRepository.findAll(ownerSpecification, pageable);
            }
            return ownerPage.map(ownerMapper::toResponseList);
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los clientes: "+ex.getMessage(), ex);
        }
    }

    public Owner getById(Long id) {
        // TODO: Consulta por ID
        return ownerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Owner not found with id: " + id));
    }

    public Owner create(OwnerRequest request) {
        // TODO: Crea un objeto nuevo
        ThirdParty existing = null;
        try {
            if(request.getThirdPartyOwner().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyOwner().getTypeDocument(), request.getThirdPartyOwner().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyOwner().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyOwner().getId());
                request.setThirdPartyOwner(this.thirdPartyMapper.toRequest(existing));
            }
            Owner owner = this.ownerMapper.toEntity(request);
            if (existing != null && request.getThirdPartyOwner().getId() != 0) {
                owner.setThirdPartyOwner(existing);
            }else {
                owner.getThirdPartyOwner().setId(null);
            }
            return this.ownerRepository.save(owner);
        }catch (Exception e) {
            throw new RuntimeException("Error creating owner error: "+e.getMessage(), e);
        }
    }

    public Owner update(Long id, OwnerRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Owner existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Owner not found");
            }
            this.ownerMapper.update(existing, request);
            return this.ownerRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Owner not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating owner error: "+e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        try {
            Owner owner = this.getById(id);
            if (owner == null) {
                throw new IllegalArgumentException("Client not found");
            }
            ThirdParty thirdParty = this.thirdPartyService.getById(owner.getThirdPartyOwner().getId());
            if (thirdParty != null) {
                //Rompe la relacion desde thirdParty
                thirdParty.setAdministrative(null);
                this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                owner.setThirdPartyOwner(null);
                OwnerRequest ownerRequest = this.ownerMapper.toRequest(owner);
                this.update(id, ownerRequest);
            }
            this.ownerRepository.delete(owner);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting owner error: "+e.getMessage(), e);
        }
    }
}
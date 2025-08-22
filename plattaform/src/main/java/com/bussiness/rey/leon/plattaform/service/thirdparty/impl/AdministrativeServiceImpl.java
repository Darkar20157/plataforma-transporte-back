package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.AdministrativeMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.*;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.AdministrativeRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.AdministrativeService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.AdministrativeSpecification;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.ClientSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdministrativeServiceImpl implements AdministrativeService {

    private final AdministrativeRepository administrativeRepository;
    private final ThirdPartyService thirdPartyService;
    private final AdministrativeMapper administrativeMapper;
    private final ThirdPartyMapper thirdPartyMapper;

    public AdministrativeServiceImpl(AdministrativeRepository administrativeRepository, ThirdPartyService thirdPartyService, AdministrativeMapper administrativeMapper, ThirdPartyMapper thirdPartyMapper) {
        this.administrativeRepository = administrativeRepository;
        this.thirdPartyService = thirdPartyService;
        this.administrativeMapper = administrativeMapper;
        this.thirdPartyMapper = thirdPartyMapper;
    }

    public Page<AdministrativeListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Administrative> administrativePage;
        try {
            if(Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                administrativePage = this.administrativeRepository.findAll(pageable);
            }else{
                Specification<Administrative> administrativeSpecification = AdministrativeSpecification.containsTextInAttributes(searchText);
                administrativePage = this.administrativeRepository.findAll(administrativeSpecification, pageable);
            }
            return administrativePage.map(administrativeMapper::toResponseList);
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los administrativos: "+ex.getMessage(), ex);
        }
    }

    public Administrative getById(Long id) {
        // TODO: Consulta por ID
        return this.administrativeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Administrative not found with id: " + id));
    }

    public Administrative create(AdministrativeRequest request) {
        // TODO: Crea un objeto nuevo
        ThirdParty existing = null;
        try {
            if(request.getThirdPartyAdministrative().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyAdministrative().getTypeDocument(), request.getThirdPartyAdministrative().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyAdministrative().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyAdministrative().getId());
                request.setThirdPartyAdministrative(this.thirdPartyMapper.toRequest(existing));
            }
            Administrative administrative = this.administrativeMapper.toEntity(request);
            if (existing != null && request.getThirdPartyAdministrative().getId() != 0) {
                administrative.setThirdPartyAdministrative(existing);
            }else{
                administrative.getThirdPartyAdministrative().setId(null);
            }
            return this.administrativeRepository.save(administrative);
        }catch (Exception e) {
            throw new RuntimeException("Error creating administrative error:"+e.getMessage(), e);
        }
    }

    public Administrative update(Long id, AdministrativeRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Administrative existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Administrative not found");
            }
            this.administrativeMapper.update(existing, request);
            //TODO: Consultar que este documento no exista para evitar duplicidad y errores por el JPA UNIQUE
            return this.administrativeRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Administrative not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating administrative error: "+e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        try {
            Administrative administrative = this.getById(id);
            if (administrative == null) {
                throw new IllegalArgumentException("Administrative not found");
            }

            ThirdParty thirdParty = this.thirdPartyService.getById(administrative.getThirdPartyAdministrative().getId());
            if (thirdParty != null) {
                //Rompe la relacion desde thirdParty
                thirdParty.setAdministrative(null);
                this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                //Rompe la relacion desde administrative
                administrative.setThirdPartyAdministrative(null);
                AdministrativeRequest administrativeRequest = this.administrativeMapper.toRequest(administrative);
                this.update(id, administrativeRequest);
            }
            this.administrativeRepository.delete(this.getById(id));
        } catch (Exception e) {
            throw new RuntimeException("Error deleting administrative error: "+e.getMessage(), e);
        }
    }
}
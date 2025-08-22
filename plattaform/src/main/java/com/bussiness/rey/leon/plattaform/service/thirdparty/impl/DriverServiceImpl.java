package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.DriverMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.DriverRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.DriverService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.ClientSpecification;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.DriverSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final ThirdPartyService thirdPartyService;
    private final DriverMapper driverMapper;
    private final ThirdPartyMapper thirdPartyMapper;

    public DriverServiceImpl(DriverRepository thirdpartyRepository, ThirdPartyService thirdPartyService, DriverMapper driverMapper, ThirdPartyMapper thirdPartyMapper) {
        this.driverRepository = thirdpartyRepository;
        this.thirdPartyService = thirdPartyService;
        this.driverMapper = driverMapper;
        this.thirdPartyMapper = thirdPartyMapper;
    }

    public Page<DriverListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Driver> driverPage;
        try {
            if(Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                driverPage = this.driverRepository.findAll(pageable);
            }else{
                Specification<Driver> driverSpecification = DriverSpecification.containsTextInAttributes(searchText);
                driverPage = this.driverRepository.findAll(driverSpecification, pageable);
            }
            return driverPage.map(driverMapper::toResponseList);
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los clientes: "+ex.getMessage(), ex);
        }
    }

    public Driver getById(Long id) {
        // TODO: Consulta por ID
        return this.driverRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Driver not found with id: " + id));
    }

    public Driver create(DriverRequest request) {
        // TODO: Crea un objeto nuevo
        ThirdParty existing = null;
        try {
            if(request.getThirdPartyDriver().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyDriver().getTypeDocument(), request.getThirdPartyDriver().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyDriver().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyDriver().getId());
                request.setThirdPartyDriver(this.thirdPartyMapper.toRequest(existing));
            }
            Driver driver = this.driverMapper.toEntity(request);
            if (existing != null && request.getThirdPartyDriver().getId() != 0) {
                driver.setThirdPartyDriver(existing);
            }else{
                driver.getThirdPartyDriver().setId(null);
            }
            return this.driverRepository.save(driver);
        }catch (Exception e) {
            throw new RuntimeException("Error creating driver error:", e);
        }
    }

    public Driver update(Long id, DriverRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Driver existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Driver not found");
            }
            this.driverMapper.update(existing, request);
            //TODO: Logica...

            return this.driverRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Driver not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating driver error: ", e);
        }
    }

    public void delete(Long id) {
        try {
            Driver driver = this.getById(id);
            if (driver == null) {
                throw new IllegalArgumentException("Client not found");
            }
            ThirdParty thirdParty = this.thirdPartyService.getById(driver.getThirdPartyDriver().getId());
            if (thirdParty != null) {
                //Rompe la relacion desde thirdParty
                thirdParty.setAdministrative(null);
                this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                driver.setThirdPartyDriver(null);
                DriverRequest driverRequest = this.driverMapper.toRequest(driver);
                this.update(id, driverRequest);
            }
            this.driverRepository.delete(driver);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting driver error: "+e.getMessage(), e);
        }
    }
}
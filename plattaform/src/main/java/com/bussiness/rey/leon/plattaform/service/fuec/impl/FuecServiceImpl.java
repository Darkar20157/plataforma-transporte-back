package com.bussiness.rey.leon.plattaform.service.fuec.impl;

import com.bussiness.rey.leon.plattaform.dto.fuec.FuecDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecListResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecRequest;
import com.bussiness.rey.leon.plattaform.mapper.fuec.FuecMapper;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.repository.fuec.FuecRepository;
import com.bussiness.rey.leon.plattaform.service.contract.ContractService;
import com.bussiness.rey.leon.plattaform.service.fuec.FuecService;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleService;
import com.bussiness.rey.leon.plattaform.specification.fuec.FuecSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FuecServiceImpl implements FuecService {

    private final FuecRepository fuecRepository;

    private final FuecMapper fuecMapper;

    private final ContractService contractService;

    private final VehicleService vehicleService;

    public FuecServiceImpl(FuecRepository fuecRepository, FuecMapper fuecMapper, ContractService contractService, VehicleService vehicleService) {
        this.fuecRepository = fuecRepository;
        this.fuecMapper = fuecMapper;
        this.contractService = contractService;
        this.vehicleService = vehicleService;
    }

    public Page<FuecListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Fuec> fuecPage;
        if (Strings.isBlank(searchText)) {
            fuecPage = this.fuecRepository.findAll(pageable);
        }else{
            Specification<Fuec> contractSpecification = FuecSpecification.containsTextInAttributes(searchText);
            fuecPage = this.fuecRepository.findAll(contractSpecification, pageable);
        }
        return fuecPage.map(fuecMapper::toResponseList);
    }

    public FuecDetailResponse getById(Long id) {
        // TODO: Consulta por ID
        try {
            Fuec fuec = this.fuecRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Fuec not found with id: " + id));

            return fuecMapper.toResponseDetail(fuec);
        }catch (Exception ex) {
            throw ex;
        }
    }

    public Fuec findEntityById(Long id) {
        Fuec fuec = this.fuecRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Fuec not found with id: " + id));
        return fuec;
    }

    public Fuec getFuecByCod(String fuecCod) {
        return this.fuecRepository.getFuecByCod(fuecCod);
    }

    public Fuec getLastFuecByContract(Long contractId) {
        return this.fuecRepository.getLastFuecByContract(contractId);
    }

    public Fuec create(FuecRequest request) {
        // TODO: Crea un objeto nuevo
        try {
            Contract contractExisting = this.contractService.findEntityById(request.getContract().getId());
            if (contractExisting == null) {
                throw new IllegalArgumentException("Contract not found");
            }
            Vehicle vehicleExisting = this.vehicleService.getById(request.getVehicle().getId());
            if (vehicleExisting == null) {
                throw new IllegalArgumentException("Vehicle not found");
            }
            if (vehicleExisting.getVehicleDocuments().isEmpty()){
                throw new RuntimeException("El vehiculo "+vehicleExisting.getPlate()+" no tiene documentos");
            }
            //Valida los Documentos de los Vehiculos
            this.validateDocumentsVehicle(vehicleExisting.getVehicleDocuments());

            //Valida los Documentos del conductor
            this.validateDocumentsDriver(vehicleExisting.getVehiclesDrivers());

            Fuec fuec = this.fuecMapper.toEntity(request);
            //TODO: Logica del fuec
            if (vehicleExisting.getOwner() != null) {
                fuec.setOwner(vehicleExisting.getOwner());
            }
            if (vehicleExisting.getAdministrative() != null) {
                fuec.setAdministrative(vehicleExisting.getAdministrative());
            }
            if (vehicleExisting.getProvider() != null) {
                fuec.setProvider(vehicleExisting.getProvider());
            }
            if (!vehicleExisting.getVehiclesDrivers().isEmpty()) {
                fuec.setFuecsDrivers(new HashSet<>(vehicleExisting.getVehiclesDrivers()));
            }

            Fuec lastFuecExistingByContract = this.getLastFuecByContract(fuec.getContract().getId());
            if (lastFuecExistingByContract != null){
                int fuecExtractNro = Integer.parseInt(lastFuecExistingByContract.getFuecExtractNro());
                String newFuecNro = String.format("%04d", fuecExtractNro + 1);
                fuec.setFuecExtractNro(newFuecNro);
            }else{
                fuec.setFuecExtractNro("0001");
            }
            Contract contract = this.contractService.findEntityById(fuec.getContract().getId());
            if (contract != null ) {
                fuec.setFuecCodComplete("4250087202025"+contract.getContractNro()+fuec.getFuecExtractNro());
            }
            return this.fuecRepository.save(fuec);
        }catch (Exception ex) {
            throw new RuntimeException("Error creating fuec error: "+ex.getMessage(), ex);
        }
    }

    public void validateDocumentsVehicle(Set<VehicleDocument> vehicleDocuments) {
        String[] documentsRequiredVehicle = {
                "TRANSIT_LICENSE",
                "OPERATION_CARD",
                "SOAT",
                "POLICY_RCC_AND_RCE",
                "TECHNOMECHANICS",
                "PREVENT",
        };
        Set<String> documentsPresent = vehicleDocuments.stream()
                .map(doc -> doc.getVehicleDocumentType().name()).collect(Collectors.toSet());

        List<String> missingDocuments = Arrays.stream(documentsRequiredVehicle)
                .filter(required -> !documentsPresent.contains(required)).collect(Collectors.toList());

        if (!missingDocuments.isEmpty()) {
            throw new IllegalArgumentException(
                    "Faltan los siguientes documentos del vehiculo: " + String.join(", ", missingDocuments)
            );
        }
    }

    public void validateDocumentsDriver(Set<Driver> drivers) {
        String[] documentsRequiredVehicle = {
                "CEDULA",
                "SOCIAL_SECURITY"
        };
        for (Driver driver: drivers) {
            Set<String> documentsPresent = driver.getThirdPartyDriver().getThirdPartyDocument().stream()
                    .map(doc -> doc.getDocumentType().name()).collect(Collectors.toSet());

            List<String> missingDocuments = Arrays.stream(documentsRequiredVehicle)
                    .filter(required -> !documentsPresent.contains(required)).collect(Collectors.toList());

            if (!missingDocuments.isEmpty()) {
                throw new IllegalArgumentException(
                        "Faltan los siguientes documentos del conductor: " + String.join(", ", missingDocuments)
                );
            }
        }
    }

    public Fuec update(Long id, FuecRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Fuec existing = this.findEntityById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Fuec not found");
            }
            Contract contractExisting = this.contractService.findEntityById(request.getContract().getId());
            if (contractExisting == null) {
                throw new IllegalArgumentException("Contract not found");
            }
            existing.setContract(contractExisting);
            Vehicle vehicleExisting = this.vehicleService.getById(request.getVehicle().getId());
            if (vehicleExisting == null) {
                throw new IllegalArgumentException("Vehicle not found");
            }
            existing.setVehicle(vehicleExisting);
            this.fuecMapper.update(existing, request);

            //TODO: Logica del fuec
            if (vehicleExisting.getOwner() != null) {
                existing.setOwner(vehicleExisting.getOwner());
            }
            if (vehicleExisting.getAdministrative() != null) {
                existing.setAdministrative(vehicleExisting.getAdministrative());
            }
            if (vehicleExisting.getProvider() != null) {
                existing.setProvider(vehicleExisting.getProvider());
            }
            if (!vehicleExisting.getVehiclesDrivers().isEmpty()) {
                existing.setFuecsDrivers(new HashSet<>(vehicleExisting.getVehiclesDrivers()));
            }
            Contract contract = this.contractService.findEntityById(existing.getContract().getId());
            if (contract != null ) {
                existing.setFuecCodComplete("4250087202025"+contract.getContractNro()+existing.getFuecExtractNro());
            }
            return this.fuecRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Fuec not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating fuec error: ", e);
        }
    }

    public void delete(Long id) {
        this.fuecRepository.deleteById(id);
    }
}
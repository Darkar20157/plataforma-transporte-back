package com.bussiness.rey.leon.plattaform.service.contract.impl;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractListResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.mapper.contract.ContractMapper;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.repository.contract.ContractRepository;
import com.bussiness.rey.leon.plattaform.service.contract.ContractService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.AdministrativeService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ClientService;
import com.bussiness.rey.leon.plattaform.specification.contract.ContractSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ClientService clientService;
    private final AdministrativeService administrativeService;
    private final ContractMapper contractMapper;

    public ContractServiceImpl(ContractRepository contractRepository, ClientService clientService, AdministrativeService administrativeService, ContractMapper contractMapper) {
        this.contractRepository = contractRepository;
        this.clientService = clientService;
        this.administrativeService = administrativeService;
        this.contractMapper = contractMapper;
    }

    public Page<ContractListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Contract> contractPage;
        if (Strings.isBlank(searchText)) {
            contractPage = this.contractRepository.findAll(pageable);
        }else{
            Specification<Contract> contractSpecification = ContractSpecification.containsTextInAttributes(searchText);
            contractPage = this.contractRepository.findAll(contractSpecification, pageable);
        }
        return contractPage.map(contractMapper::toResponseList);
    }

    public Contract findEntityById(Long id) {
        Contract contract = this.contractRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contract not found with id: " + id));
        return contract;
    }

    public ContractDetailResponse getById(Long id) {
        Contract contract = this.contractRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contract not found with id: " + id));
        return this.contractMapper.toResponseDetail(contract);
    }

    public List<Contract> getAllList() {
        // TODO: Trae una lista de datos
        List<Contract> contractPage = this.contractRepository.findAll();
        return contractPage;
    }

    public List<Contract> getByContractNro(String contractNumber) {
        return this.contractRepository.getByContractNro(contractNumber);
    }

    public Contract getContractsByClient(Long clientId) {
        return this.contractRepository.getContractsByClient(clientId);
    }

    public Contract getLastContract() {
        return this.contractRepository.getLastContract();
    }

    public Contract create(ContractRequest request) {
        // TODO: Crea un objeto nuevo
        try {
            Client client = this.clientService.getById(request.getClient().getId());
            if (client == null) {
                throw new IllegalArgumentException("Client not found");
            }
            Administrative administrative = this.administrativeService.getById(request.getAdministrative().getId());
            if (administrative == null) {
                throw new IllegalArgumentException("Administrative not found");
            }
            Contract contract = this.contractMapper.toEntity(request);
            //TODO: Logica del contrato
            Contract existing = this.contractRepository.getContractsByClient(contract.getClient().getId());

            //Valida si ese cliente aun tiene un contrato vigente, si lo tiene
            Date day = new Date();
            if (existing != null && existing.getEndDate().after(day)) {
                throw new RuntimeException("La fecha del contrato anterior aun es valida");
            }
            Contract lastContract = this.contractRepository.getLastContract();
            int contractNroBefore = Integer.parseInt(lastContract == null ? "0000": lastContract.getContractNro());
            String newContractNro = String.format("%04d", contractNroBefore + 1);
            contract.setContractNro(newContractNro);
            return contractRepository.save(contract);
        }catch (Exception e) {
            throw new RuntimeException("Error creating contract error: "+e.getMessage(), e);
        }
    }

    public Contract update(Long id, ContractRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Contract existing = this.findEntityById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Contract not found");
            }
            Client client = this.clientService.getById(request.getClient().getId());
            if (client == null) {
                throw new IllegalArgumentException("Client not found");
            }
            existing.setClient(client);
            Administrative administrative = this.administrativeService.getById(request.getAdministrative().getId());
            if (administrative == null) {
                throw new IllegalArgumentException("Administrative not found");
            }
            existing.setAdministrative(administrative);
            this.contractMapper.update(existing, request);

            return contractRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Contract not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating contract error: ", e);
        }
    }

    public void delete(Long id) {
        try {
            Contract contract = this.findEntityById(id);
            if (contract == null) {
                throw new IllegalArgumentException("Contract not found");
            }
            this.contractRepository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting contract error: ", e);
        }
    }
}
package com.bussiness.rey.leon.plattaform.service.thirdparty.impl;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ClientMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.ClientRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ClientService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.ClientSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ThirdPartyService thirdPartyService;
    private final ClientMapper clientMapper;
    private final ThirdPartyMapper thirdPartyMapper;

    public ClientServiceImpl(ClientRepository clientRepository, ThirdPartyService thirdPartyService, ClientMapper clientMapper, ThirdPartyMapper thirdPartyMapper) {
        this.clientRepository = clientRepository;
        this.thirdPartyService = thirdPartyService;
        this.clientMapper = clientMapper;
        this.thirdPartyMapper = thirdPartyMapper;
    }

    public Page<ClientListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos
        Page<Client> clientPage;
        try {
            if(Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                clientPage = this.clientRepository.findAll(pageable);
            }else{
                Specification<Client> clientSpecification = ClientSpecification.containsTextInAttributes(searchText);
                clientPage = this.clientRepository.findAll(clientSpecification, pageable);
            }
            return clientPage.map(clientMapper::toResponseList);
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los clientes: "+ex.getMessage(), ex);
        }
    }

    public Client getById(Long id) {
        // TODO: Consulta por ID
        return this.clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found with id: " + id));
    }

    public Client create(ClientRequest request) {
        // TODO: Crea un objeto nuevo
        ThirdParty existing = null;
        try {
            if(request.getThirdPartyClient().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyClient().getTypeDocument(), request.getThirdPartyClient().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyClient().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyClient().getId());
            }
            Client client = this.clientMapper.toEntity(request);
            if (existing != null && request.getThirdPartyClient().getId() != 0) {
                client.setThirdPartyClient(existing);
            }else {
                client.getThirdPartyClient().setId(null);
            }
            return this.clientRepository.save(client);
        }catch (Exception e) {
            throw new RuntimeException("Error creating client error: "+e.getMessage() , e);
        }
    }

    public Client update(Long id, ClientRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Client existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Client not found");
            }
            this.clientMapper.update(existing, request);
            return this.clientRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Client not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating client error: "+e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        try {
            Client client = this.getById(id);
            if (client == null) {
                throw new IllegalArgumentException("Client not found");
            }
            ThirdParty thirdParty = this.thirdPartyService.getById(client.getThirdPartyClient().getId());
            if (thirdParty != null) {
                //Rompe la relacion desde thirdParty
                thirdParty.setAdministrative(null);
                this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                client.setThirdPartyClient(null);
                ClientRequest clientRequest = this.clientMapper.toRequest(client);
                this.update(id, clientRequest);
            }
            this.clientRepository.delete(client);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting client error: "+e.getMessage(), e);
        }
    }
}
package com.bussiness.rey.leon.plattaform.service.vehicle.impl;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdPartyDocument;
import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;
import com.bussiness.rey.leon.plattaform.repository.vehicle.VehicleDocumentRepository;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleDocumentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleDocumentServiceImpl implements VehicleDocumentService {

    private final VehicleDocumentRepository vehicleRepository;
    
    public VehicleDocumentServiceImpl(VehicleDocumentRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<VehicleDocument> getAll() {
        return vehicleRepository.findAll();
    }

    public VehicleDocument getById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("VehicleDocument not found with id: " + id));
    }

    public VehicleDocument getByVehicleDocument(VehicleDocumentType vehicleDocumentType, String path) {
        return this.vehicleRepository.getByVehicleDocumentType(vehicleDocumentType, path);
    }

    public VehicleDocument create(VehicleDocument request) {
        return vehicleRepository.save(request);
    }

    public VehicleDocument update(Long id, VehicleDocument request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        return vehicleRepository.save(request);
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
}
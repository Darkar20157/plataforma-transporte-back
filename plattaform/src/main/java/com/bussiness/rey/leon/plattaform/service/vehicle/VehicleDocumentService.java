package com.bussiness.rey.leon.plattaform.service.vehicle;

import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;

import java.util.List;

public interface VehicleDocumentService {
    List<VehicleDocument> getAll();

    VehicleDocument getById(Long id);

    VehicleDocument getByVehicleDocument(VehicleDocumentType vehicleDocumentType, String path);

    VehicleDocument create(VehicleDocument request);

    VehicleDocument update(Long id, VehicleDocument request);

    void delete(Long id);
}
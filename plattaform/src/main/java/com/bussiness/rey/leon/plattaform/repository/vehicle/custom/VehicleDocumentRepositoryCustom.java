package com.bussiness.rey.leon.plattaform.repository.vehicle.custom;

import com.bussiness.rey.leon.plattaform.model.thirdparty.enums.DocumentType;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.model.vehicle.enums.VehicleDocumentType;

public interface VehicleDocumentRepositoryCustom {

    VehicleDocument getByVehicleDocumentType(VehicleDocumentType vehicleDocumentType, String path);

}

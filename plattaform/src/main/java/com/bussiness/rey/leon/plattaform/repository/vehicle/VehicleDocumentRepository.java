package com.bussiness.rey.leon.plattaform.repository.vehicle;

import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import com.bussiness.rey.leon.plattaform.repository.vehicle.custom.VehicleDocumentRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleDocumentRepository extends JpaRepository<VehicleDocument, Long>, VehicleDocumentRepositoryCustom {
    // Puedes agregar métodos personalizados aquí si es necesario
}

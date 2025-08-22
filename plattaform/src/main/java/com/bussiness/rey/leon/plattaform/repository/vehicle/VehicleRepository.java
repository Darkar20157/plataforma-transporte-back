package com.bussiness.rey.leon.plattaform.repository.vehicle;

import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.repository.vehicle.custom.VehicleDocumentRepositoryCustom;
import com.bussiness.rey.leon.plattaform.repository.vehicle.custom.VehicleRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long>, JpaSpecificationExecutor<Vehicle>, VehicleRepositoryCustom {
    // Puedes agregar métodos personalizados aquí si es necesario

}

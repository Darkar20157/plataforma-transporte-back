package com.bussiness.rey.leon.plattaform.service.vehicle.impl;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleListResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleMinimalResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.mapper.vehicle.VehicleMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.repository.vehicle.VehicleRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.AdministrativeService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.DriverService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.OwnerService;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ProviderService;
import com.bussiness.rey.leon.plattaform.service.vehicle.VehicleService;
import com.bussiness.rey.leon.plattaform.specification.thirdparty.ClientSpecification;
import com.bussiness.rey.leon.plattaform.specification.vehicle.VehicleSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final OwnerService ownerService;
    private final ProviderService providerService;
    private final AdministrativeService administrativeService;
    private final DriverService driverService;

    public VehicleServiceImpl(VehicleRepository vehicleRepository, VehicleMapper vehicleMapper, OwnerService ownerService, ProviderService providerService, AdministrativeService administrativeService, DriverService driverService) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
        this.ownerService = ownerService;
        this.providerService = providerService;
        this.administrativeService = administrativeService;
        this.driverService = driverService;
    }

    public Page<VehicleListResponse> getAll(Pageable pageable, String searchText) {
        // TODO: Trae una lista de datos

        Page<Vehicle> vehiclePage;
        if (Strings.isBlank(searchText)) {
            vehiclePage = this.vehicleRepository.findAll(pageable);
        }else{
            Specification<Vehicle> vehicleSpecification = VehicleSpecification.containsTextInAttributes(searchText);
            vehiclePage = this.vehicleRepository.findAll(vehicleSpecification, pageable);
        }

        return vehiclePage.map(vehicleMapper::toListDto);
    }

    public Vehicle getById(Long id) {
        // TODO: Consulta por ID
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id: " + id));
        if (vehicle.getAdministrative() != null) {
            vehicle.getAdministrative().getId();
        }
        vehicle.getVehiclesDrivers().size();
        return vehicle;
    }

    public List<VehicleMinimalResponse> getAllList() {
        // TODO: Trae una lista de datos
        List<VehicleMinimalResponse> vehicles = this.vehicleRepository.getListVehicle();
        return vehicles;
    }

    public Vehicle create(VehicleRequest request) {
        // TODO: Crea un objeto nuevo
        try {
            Vehicle vehicle = this.vehicleMapper.toEntity(request);
            //TODO: Logica...
            return this.vehicleRepository.save(vehicle);
        }catch (Exception e) {
            throw new RuntimeException("Error creating vehicle error:", e);
        }
    }

    public Vehicle update(Long id, VehicleRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            Vehicle existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("Vehicle not found");
            }
            if (request.getOwner() != null && request.getOwner().getId() != null) {
                existing.setOwner(ownerService.getById(request.getOwner().getId()));
            }

            if (request.getProvider() != null && request.getProvider().getId() != null) {
                existing.setProvider(providerService.getById(request.getProvider().getId()));
            }

            if (request.getAdministrative() != null && request.getAdministrative().getId() != null) {
                existing.setAdministrative(administrativeService.getById(request.getAdministrative().getId()));
            }

            if (request.getVehiclesDrivers() != null && !request.getVehiclesDrivers().isEmpty()) {
                Set<Driver> updatedDrivers = request.getVehiclesDrivers().stream()
                        .map(driverDTO -> driverService.getById(driverDTO.getId()))
                        .collect(Collectors.toSet());
                existing.setVehiclesDrivers(updatedDrivers);
            }


            this.vehicleMapper.update(existing, request);
            if (existing.getId() == null) {
                existing.setId(id);
            }
            // TODO: Logica...
            return this.vehicleRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("Vehicle not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid administrative data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating vehicle error: ", e);
        }
    }

    public void delete(Long id) {
        try {
            Vehicle vehicle = this.getById(id);
            if (vehicle == null) {
                throw new IllegalArgumentException("Vehicle not found");
            }
            if (vehicle.getOwner() != null) {
                vehicle.setOwner(null);
            }
            if (vehicle.getAdministrative() != null) {
                vehicle.setAdministrative(null);
            }
            if(!vehicle.getVehiclesDrivers().isEmpty()) {
                vehicle.setVehiclesDrivers(new HashSet<>());
            }
            this.vehicleRepository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting vehicle error: ", e);
        }
    }
}
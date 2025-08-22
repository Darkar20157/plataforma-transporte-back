package com.bussiness.rey.leon.plattaform.mapper.vehicle;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleListResponse;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.AdministrativeMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.DriverMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.OwnerMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ProviderMapper;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    VehicleMapper INSTANCE = Mappers.getMapper(VehicleMapper.class);

    Vehicle toEntity(VehicleRequest dto);

    VehicleRequest toRequest(Vehicle entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "provider", ignore = true)
    @Mapping(target = "administrative", ignore = true)
    @Mapping(target = "vehiclesDrivers", ignore = true)
    void update(@MappingTarget Vehicle entity, VehicleRequest dto);

    VehicleListResponse toListDto(Vehicle vehicle);
}

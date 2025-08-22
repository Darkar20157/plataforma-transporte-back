package com.bussiness.rey.leon.plattaform.mapper.vehicle;

import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleDocumentRequest;
import com.bussiness.rey.leon.plattaform.dto.vehicle.VehicleRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.OwnerMapper;
import com.bussiness.rey.leon.plattaform.model.vehicle.Vehicle;
import com.bussiness.rey.leon.plattaform.model.vehicle.VehicleDocument;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface VehicleDocumentMapper {

    VehicleDocumentMapper INSTANCE = Mappers.getMapper(VehicleDocumentMapper.class);

    @Mapping(target = "id", ignore = true)
    VehicleDocument toEntity(VehicleDocumentRequest dto);

    VehicleDocumentRequest toRequest(VehicleDocument entity);

    void update(@MappingTarget VehicleDocument entity, VehicleDocumentRequest dto);
}

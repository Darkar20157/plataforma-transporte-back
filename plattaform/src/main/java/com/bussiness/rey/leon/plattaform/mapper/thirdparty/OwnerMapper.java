package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.OwnerRequest;
import com.bussiness.rey.leon.plattaform.mapper.vehicle.VehicleMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",
        uses =
                {
                        ThirdPartyMapper.class,
                        VehicleMapper.class,
                }
)
public interface OwnerMapper {

    OwnerMapper INSTANCE = Mappers.getMapper(OwnerMapper.class);

    Owner toEntity(OwnerRequest dto);

    OwnerRequest toRequest(Owner owner);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Owner entity, OwnerRequest dto);

    OwnerListResponse toResponseList(Owner entity);
}

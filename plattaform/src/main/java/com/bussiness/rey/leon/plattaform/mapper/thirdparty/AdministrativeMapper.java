package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ThirdPartyMapper.class })
public interface AdministrativeMapper {

    AdministrativeMapper INSTANCE = Mappers.getMapper(AdministrativeMapper.class);

    Administrative toEntity(AdministrativeRequest dto);

    AdministrativeRequest toRequest(Administrative entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Administrative entity, AdministrativeRequest dto);

    AdministrativeListResponse toResponseList(Administrative entity);
}

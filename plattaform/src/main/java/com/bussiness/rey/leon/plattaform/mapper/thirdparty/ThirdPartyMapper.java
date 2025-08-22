package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ThirdPartyRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ThirdPartyMapper {

    ThirdParty toEntity(ThirdPartyRequest dto);

    ThirdPartyRequest toRequest(ThirdParty entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget ThirdParty entity, ThirdPartyRequest dto);
}

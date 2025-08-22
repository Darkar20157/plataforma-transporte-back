package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ProviderRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Provider;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ThirdPartyMapper.class })
public interface ProviderMapper {

    ProviderMapper INSTANCE = Mappers.getMapper(ProviderMapper.class);

    Provider toEntity(ProviderRequest dto);

    ProviderRequest toRequest(Provider entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Provider entity, ProviderRequest dto);

    ProviderListResponse toResponseList(Provider entity);
}

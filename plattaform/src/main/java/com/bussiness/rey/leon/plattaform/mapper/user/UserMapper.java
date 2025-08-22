package com.bussiness.rey.leon.plattaform.mapper.user;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.dto.users.UserRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ClientMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.users.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ThirdPartyMapper.class })
public interface UserMapper {

    UserMapper INTANCE = Mappers.getMapper(UserMapper.class);

    User toEntity(UserRequest dto);

    UserRequest toRequest(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    void update(@MappingTarget User entity, UserRequest dto);
}

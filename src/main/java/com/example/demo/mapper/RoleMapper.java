package com.example.demo.mapper;


import com.example.demo.dto.request.RoleRequest;
import com.example.demo.dto.response.RoleResponse;
import com.example.demo.identity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping( target = "permissions", ignore = true )
    Role toRole(RoleRequest request);
    RoleResponse toRoleReponse(Role role);
}

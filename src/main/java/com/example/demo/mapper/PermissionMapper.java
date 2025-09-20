package com.example.demo.mapper;


import com.example.demo.dto.request.PermissionRequest;
import com.example.demo.dto.response.PermissionResponse;
import com.example.demo.identity.Permission;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
//    @Mapping(target = "id", ignore = true)
Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission request);

}

package com.example.demo.service;


import com.example.demo.dto.request.PermissionRequest;
import com.example.demo.dto.response.PermissionResponse;
import com.example.demo.identity.Permission;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.reponsitory.PermissionResponsitory;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class PermissionService {

    @Autowired
    PermissionResponsitory  permissionResponsitory;
    @Autowired
    PermissionMapper permissionMapper;
    public PermissionResponse create(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        permission = permissionResponsitory.save(permission);
        return  permissionMapper.toPermissionResponse(permission);
    }
    public List<PermissionResponse> findAll() {
        var permissions = permissionResponsitory.findAll();
        return permissions.stream().map(permissionMapper::toPermissionResponse).toList();
    }

    public void delete(String permission) {
        permissionResponsitory.deleteById(permission);
    }

}

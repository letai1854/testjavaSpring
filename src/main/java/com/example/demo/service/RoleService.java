package com.example.demo.service;


import com.example.demo.dto.request.RoleRequest;
import com.example.demo.dto.response.RoleResponse;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.reponsitory.PermissionResponsitory;
import com.example.demo.reponsitory.RoleResponsitory;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
@Slf4j
public class RoleService {
        RoleResponsitory  roleResponsitory;
        RoleMapper roleMapper;
        PermissionMapper permissionMapper;
        PermissionResponsitory  permissionResponsitory;

        public RoleResponse create(RoleRequest request){
            var role = roleMapper.toRole(request);
            var permissions = permissionResponsitory.findAllById(request.getPermissions());
            role.setPermissions(new HashSet<>(permissions));
            role = roleResponsitory.save(role);
            return roleMapper.toRoleReponse(role);
        }
        public List<RoleResponse> findAll(){
            return  roleResponsitory.findAll().stream().map(roleMapper::toRoleReponse).toList();
        }
        public void delete(String role){
            roleResponsitory.deleteById(role);
        }
}

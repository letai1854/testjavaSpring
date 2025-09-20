package com.example.demo.reponsitory;

import com.example.demo.identity.Permission;
import com.example.demo.mapper.UserMapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PermissionResponsitory extends JpaRepository<Permission, String> {
}

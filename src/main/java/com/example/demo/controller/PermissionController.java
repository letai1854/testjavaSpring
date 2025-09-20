package com.example.demo.controller;


import com.example.demo.dto.request.ApiResponse;
import com.example.demo.dto.request.PermissionRequest;
import com.example.demo.dto.response.PermissionResponse;
import com.example.demo.identity.User;
import com.example.demo.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class PermissionController {

        PermissionService permissionService;

        @PostMapping
        ApiResponse<PermissionResponse> create(@RequestBody PermissionRequest request) {
            return  ApiResponse.<PermissionResponse>builder()
                    .result(permissionService.create(request))
                    .build();
        };

        @GetMapping
       ApiResponse <List<PermissionResponse>> getAll() {
            return  ApiResponse.<List<PermissionResponse>>builder().result(permissionService.findAll()).build();
        }
        @DeleteMapping("/{permission}")
    ApiResponse<Void> deleteById(@PathVariable String permission) {
            permissionService.delete(permission);
            return  ApiResponse.<Void>builder().build();
        }
}

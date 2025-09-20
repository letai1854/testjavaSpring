package com.example.demo.controller;


import com.example.demo.dto.request.ApiResponse;
import com.example.demo.dto.request.UserCreationRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.identity.User;
import com.example.demo.reponsitory.UserReponsitory;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class UserController {
    @Autowired
    UserService  userService;

    @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request){
        ApiResponse<User> response = new ApiResponse<>();
        response.setResult(userService.createRequest(request));
        return response;
    }
    @GetMapping
    ApiResponse< List<User>> getUsers(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info(authentication.getName()+" "+authentication.getAuthorities());
        authentication.getAuthorities().forEach(authority -> log.info(authority.getAuthority()));
        return  ApiResponse.<List<User>>builder().result(userService.getAllUser()).build();
    }
    @GetMapping("/{userId}")
    UserResponse getUser(@PathVariable("userId") String userId){
        return  userService.getUser(userId);
    }
    @PutMapping("/{userId}")
    UserResponse updateUser(@PathVariable String userId,  @RequestBody UserUpdateRequest request){
        return userService.UpdateUser(userId,request);
    }
    @DeleteMapping("/{userId}")
    String deleteUser(@PathVariable String userId){
         userService.deleteUser(userId);
         return "success";
    }

    @GetMapping("/myInfo")
    ApiResponse<UserResponse> getMyInfo(){
        return  ApiResponse.<UserResponse>builder().result(userService.getMyInfo()).build();
    }


}

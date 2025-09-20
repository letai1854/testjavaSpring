package com.example.demo.service;

import com.example.demo.dto.request.UserCreationRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.enums.Role;
import com.example.demo.exception.AppException;
import com.example.demo.exception.ErrorCode;
import com.example.demo.identity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.reponsitory.RoleResponsitory;
import com.example.demo.reponsitory.UserReponsitory;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
@Slf4j
public class UserService {
    @Autowired
    UserReponsitory  userReponsitory;
    RoleResponsitory  roleResponsitory;
    @Autowired
    UserMapper userMapper;
    @Autowired
    PasswordEncoder passwordEncoder;

    public User createRequest(UserCreationRequest request){

        if(userReponsitory.existsByUsername(request.getUsername())){
            throw  new AppException(ErrorCode.USER_EXITED);
        }
        User user = userMapper.toUser(request);
//        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        HashSet<String> roles = new HashSet<>();
        roles.add(Role.USER.name());
        //user.setRoles(roles);

        return userReponsitory.save(user);
    }

//    @PreAuthorize("hasRole('ADMIN')")
        @PreAuthorize("hasAuthority('Update_data')")
    public List<User> getAllUser(){
        log.info("In method log user");
        return userReponsitory.findAll();
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getUser(String id){
        return userMapper.toUserResponse( userReponsitory.findById(id).orElseThrow(()->new RuntimeException("User not found!")));
    }

    public UserResponse getMyInfo(){
        var context =  SecurityContextHolder.getContext();
        String name =  context.getAuthentication().getName();
        User user = userReponsitory.findByUsername(name).orElseThrow(()->new AppException(ErrorCode.USER_NOT_EXITED));
        return userMapper.toUserResponse(user);
     }


    public void deleteUser(String id){
        userReponsitory.deleteById(id);
    }

    public UserResponse UpdateUser(String userId, UserUpdateRequest  request){

        User user = userReponsitory.findById(userId).orElseThrow(()->new RuntimeException("User not found!"));
        userMapper.updateUser(user,request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        var roles = roleResponsitory.findAllById(request.getRoles());
        user.setRoles(new  HashSet<>(roles));
        return userMapper.toUserResponse(userReponsitory.save(user));
    }
}

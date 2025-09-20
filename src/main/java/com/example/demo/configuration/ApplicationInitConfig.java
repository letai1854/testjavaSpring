package com.example.demo.configuration;


import com.example.demo.controller.UserController;
import com.example.demo.dto.request.UserCreationRequest;
import com.example.demo.dto.response.AuthenticationResponse;
import com.example.demo.enums.Role;
import com.example.demo.identity.User;
import com.example.demo.reponsitory.UserReponsitory;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Slf4j
public class ApplicationInitConfig {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserReponsitory userReponsitory) {
        return args -> {
            if (userReponsitory.findByUsername("admin").isEmpty()) {
                var roles = new HashSet<String>();
                roles.add(Role.ADMIN.name() );
                User user = User.builder()
                        .username("admin")
                      //  .roles(roles)
                        .password(passwordEncoder.encode("admin"))
                        .build();
                userReponsitory.save(user);
                log.warn("admin user has been registered ");
            }


        };
    }
}



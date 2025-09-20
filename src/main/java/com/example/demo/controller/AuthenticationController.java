package com.example.demo.controller;


import com.example.demo.dto.request.ApiResponse;
import com.example.demo.dto.request.AuthenticationRequest;
import com.example.demo.dto.request.InstropectRequest;
import com.example.demo.dto.response.AuthenticationResponse;
import com.example.demo.dto.response.InstropectResponse;
import com.example.demo.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.text.ParseException;

import static java.util.stream.DoubleStream.builder;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;
    private final RestClient.Builder builder;

    @PostMapping("/token")
    ApiResponse<AuthenticationResponse> Authentication (@RequestBody AuthenticationRequest request){
        var result =  authenticationService.authenticate(request);
        return  ApiResponse.<AuthenticationResponse>builder().result(result).build();
    }
    @PostMapping("/instropect")
    ApiResponse<InstropectResponse> authenticate(@RequestBody InstropectRequest request) throws ParseException, JOSEException {
        var result = authenticationService.Instropect(request);
        return ApiResponse.<InstropectResponse>builder()
                .result(result)
                .build();
    }
}

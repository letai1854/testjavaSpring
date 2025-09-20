package com.example.demo.service;


import com.example.demo.dto.request.AuthenticationRequest;
import com.example.demo.dto.request.InstropectRequest;
import com.example.demo.dto.response.AuthenticationResponse;
import com.example.demo.dto.response.InstropectResponse;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.exception.AppException;
import com.example.demo.exception.ErrorCode;
import com.example.demo.identity.User;
import com.example.demo.reponsitory.UserReponsitory;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.Collection;
import java.util.Date;
import java.util.StringJoiner;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class AuthenticationService {

    UserReponsitory  userReponsitory;
    @NonFinal
    @Value("${jwt.signerkey}")
    protected String SINGER_KEY;



    public InstropectResponse Instropect(InstropectRequest request) throws JOSEException, ParseException {
        var token = request.getToken();
        JWSVerifier verifier = new MACVerifier(SINGER_KEY.getBytes());
        SignedJWT signedJWT = SignedJWT.parse(token);
        Date expiryTime =  signedJWT.getJWTClaimsSet().getExpirationTime();
        var  verified =  signedJWT.verify(verifier);

//        return  InstropectResponse.builder()
//                .valid(verified && expiryTime.after(new Date()))
//                .build();

        return  InstropectResponse.builder()
                .valid(verified)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request){
        var user =  userReponsitory.findByUsername(request.getUsername()).
                orElseThrow(()->new AppException(ErrorCode.USER_NOT_EXITED));
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        boolean authenticated =   passwordEncoder.matches(request.getPassword(),user.getPassword());
        if(!authenticated){
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        var token = generateToken(user);

        return AuthenticationResponse.builder().authenticated(true).token(token).build();

    }
    private  String generateToken(User user){
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);

        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .issueTime(new Date())
//                .expirationTime(new Date(System.currentTimeMillis() + 3600_000))
                .claim("scope",buildScope(user))
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(header,payload);

        try {
            jwsObject.sign(new MACSigner(SINGER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
    }
    private String buildScope(User user){
        StringJoiner stringJoiner = new StringJoiner(" ");
        if( !user.getRoles().isEmpty()){
           user.getRoles().forEach(role ->{
               stringJoiner.add("ROLE_"+role.getName());
               if(!role.getPermissions().isEmpty()){
                   role.getPermissions().forEach(permission ->stringJoiner.add(permission.getName()));
               }
           });
        }
        return stringJoiner.toString();
    }

}

package com.kshrd.demospringjwtpp.controller;

import com.kshrd.demospringjwtpp.jwt.JwtUtils;
import com.kshrd.demospringjwtpp.model.entity.AppUser;
import com.kshrd.demospringjwtpp.model.request.LoginRequest;
import com.kshrd.demospringjwtpp.model.request.RegisterRequest;
import com.kshrd.demospringjwtpp.model.response.ApiResponse;
import com.kshrd.demospringjwtpp.repository.AppUserRepository;
import com.kshrd.demospringjwtpp.service.AppUserService;
import com.kshrd.demospringjwtpp.utils.SecurityUtils;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtils jwtUtils;
    private final AuthenticationManager authManager;
    private final AppUserService appUserService;
    private  final PasswordEncoder passwordEncoder;
    private final AppUserRepository appUserRepository;

    @PostMapping
    public ApiResponse<String> login(@RequestBody LoginRequest request) {

       try {
           authManager.authenticate(new UsernamePasswordAuthenticationToken(
                   request.getEmail(),
                   request.getPassword())
           );

           String token = jwtUtils.generateToken(request.getEmail());

           return ApiResponse.<String>builder()
                   .message("login successfully")
                   .status(HttpStatus.OK)
                   .timestamp(Instant.now())
                   .payload(token)
                   .build();

       } catch (Exception e) {
           System.out.println(e);
       }

        return null;
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/me")
    public String updateMe() {
        System.out.println(SecurityUtils.getCurrentEmail());
        return SecurityUtils.getCurrentEmail();
    }


    @PostMapping("/register")
    public ApiResponse<RegisterRequest> register(@RequestBody RegisterRequest request) throws Exception {

        AppUser user = new AppUser();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));


        appUserService.registerUser(user);
        Integer appUserId = user.getUserId();
        System.out.println("the id is "+ appUserId) ;
        appUserRepository.insertUserRole(appUserId , 2) ;


        return ApiResponse.<RegisterRequest>builder()
                .message("User registered successfully")
                .status(HttpStatus.CREATED)
                .timestamp(Instant.now())
                .payload(request)
                .build();
    }
}

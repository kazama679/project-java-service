package com.ra.projectJavaService.controller;

import com.ra.projectJavaService.model.dto.request.UserDTO;
import com.ra.projectJavaService.model.dto.request.UserLogin;
import com.ra.projectJavaService.model.dto.response.APIResponse;
import com.ra.projectJavaService.model.dto.response.JWTResponse;
import com.ra.projectJavaService.model.entity.User;
import com.ra.projectJavaService.security.UserPrincipal;
import com.ra.projectJavaService.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<APIResponse<User>> register(@Valid @RequestBody UserDTO user) {
        User newUser = userService.register(user);
        return ResponseEntity.status(201).body(
                APIResponse.<User>builder().message("Đăng ký thành công").data(newUser).success(true).timestamp(LocalDateTime.now()).build());
    }

    @PostMapping("/login")
    public ResponseEntity<APIResponse<JWTResponse>> login(@Valid @RequestBody UserLogin userLogin) {
        JWTResponse jwtResponse = userService.authenticate(userLogin.getUsername(), userLogin.getPassword());
        return ResponseEntity.ok(APIResponse.<JWTResponse>builder().message("Đăng nhập thành công").data(jwtResponse).success(true).timestamp(LocalDateTime.now()).build());
    }

    @PostMapping("/logout")
    public ResponseEntity<APIResponse<String>> logout(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        userService.logout(userPrincipal.getUsername());
        return ResponseEntity.ok(
                APIResponse.<String>builder().message("Đăng xuất thành công").success(true).timestamp(LocalDateTime.now()).build());
    }
}
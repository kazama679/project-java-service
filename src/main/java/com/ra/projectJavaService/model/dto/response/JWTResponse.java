package com.ra.projectJavaService.model.dto.response;

import com.ra.projectJavaService.model.entity.StatusRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JWTResponse {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phoneNumber;
    private StatusRole role;
    private String token;
}

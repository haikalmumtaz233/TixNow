package com.tixnow.clientApp.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ===== DTO: AuthResult
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResult {
    private Long userId;
    private String userName;
    private String userEmail;
    private String userRole;
}

package com.tixnow.clientApp.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResult {
    private Long userId;
    private String userName;
    private String userEmail;
    private String userRole;

    public String getRole() {
        return userRole;
    }

    public String getName() {
        return userName;
    }

    public String getEmail() {
        return userEmail;
    }
}

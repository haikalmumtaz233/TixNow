package com.example.serverapp.payload;

// ===== DTO

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {
    private String userEmail;
    private String password;
}

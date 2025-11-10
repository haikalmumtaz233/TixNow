package com.example.serverapp.payload;

// ===== DTO

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    private String userName;
    private String userEmail;
    private String password;
}

package com.example.serverapp.payload;

// ===== DTO

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResult {
    private Long userId;
    private String userName;
    private String userEmail;
    private String userRole;
}

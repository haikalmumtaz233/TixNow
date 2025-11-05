package com.example.serverapp.payload;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthResult {
    private boolean success;
    private String message;
    private String email;
    private String role;

    public static AuthResult ok(String email, String role) {
        AuthResult r = new AuthResult();
        r.success = true;
        r.message = "OK";
        r.email = email;
        r.role = role;
        return r;
    }

    public static AuthResult fail(String message) {
        AuthResult r = new AuthResult();
        r.success = false;
        r.message = message;
        return r;
    }
}

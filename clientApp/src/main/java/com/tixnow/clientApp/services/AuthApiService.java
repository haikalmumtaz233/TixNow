package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.dto.auth.RegisterRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthApiService {

    // ===== Dependencies
    private final RestClient restClient;

    // ===== Cookie Helpers
    private String getBeCookie(HttpSession session) {
        Object v = session.getAttribute("BE_JSESSIONID");
        if (v == null)
            return null;
        String c = v.toString();
        if (!c.contains("JSESSIONID"))
            c = "JSESSIONID=" + c;
        return c;
    }

    private void saveBeCookie(HttpSession session, HttpHeaders headers) {
        List<String> cookies = headers.get(HttpHeaders.SET_COOKIE);
        if (cookies == null)
            return;
        for (String c : cookies) {
            if (c != null && c.contains("JSESSIONID")) {
                String value = c.split(";", 2)[0];
                session.setAttribute("BE_JSESSIONID", value);
                return;
            }
        }
    }

    // ===== Auth: Login
    public AuthResult login(LoginRequest req, HttpSession session) {
        try {
            ResponseEntity<AuthResult> res = restClient.post()
                    .uri("/auth/login")
                    .body(Map.of("userEmail", req.getEmail(), "password", req.getPassword()))
                    .retrieve()
                    .toEntity(AuthResult.class);
            saveBeCookie(session, res.getHeaders());
            AuthResult body = res.getBody();
            if (body != null)
                session.setAttribute("FE_USER", body);
            return body;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode().is4xxClientError())
                return null;
            throw e;
        }
    }

    // ===== Auth: Register
    public AuthResult register(RegisterRequest req, HttpSession session) {
        ResponseEntity<AuthResult> res = restClient.post()
                .uri("/auth/register")
                .body(req)
                .retrieve()
                .toEntity(AuthResult.class);
        saveBeCookie(session, res.getHeaders());
        AuthResult body = res.getBody();
        if (body != null)
            session.setAttribute("FE_USER", body);
        return body;
    }

    // ===== Auth: Me
    public AuthResult me(HttpSession session) {
        String cookie = getBeCookie(session);
        try {
            ResponseEntity<AuthResult> res = restClient.get()
                    .uri("/auth/me")
                    .header(HttpHeaders.COOKIE, cookie == null ? "" : cookie)
                    .retrieve()
                    .toEntity(AuthResult.class);
            return res.getBody();
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode().is4xxClientError())
                return null;
            throw e;
        }
    }

    // ===== Auth: Logout
    public void logout(HttpSession session) {
        String cookie = getBeCookie(session);
        try {
            restClient.post()
                    .uri("/auth/logout")
                    .header(HttpHeaders.COOKIE, cookie == null ? "" : cookie)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception ignored) {
        }
        session.removeAttribute("FE_USER");
        session.removeAttribute("BE_JSESSIONID");
    }
}

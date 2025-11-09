package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.dto.auth.RegisterRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class AuthApiService {
    private final RestClient backend;

    // ===== Cookie helpers =====
    private void storeBackendSessionCookie(ResponseEntity<?> resp, HttpSession session) {
        String setCookie = resp.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
        if (setCookie != null && setCookie.contains("JSESSIONID")) {
            String jsid = null;
            for (String part : setCookie.split(";")) {
                part = part.trim();
                if (part.startsWith("JSESSIONID=")) {
                    jsid = part.substring("JSESSIONID=".length());
                    break;
                }
            }
            if (jsid != null) {
                session.setAttribute("BE_JSESSIONID", jsid);
                session.setAttribute("JSESSIONID", jsid);
            }
        }
    }

    private RestClient.RequestHeadersSpec<?> withSessionCookie(RestClient.RequestHeadersSpec<?> spec,
            HttpSession session) {
        Object jsid = session.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = session.getAttribute("JSESSIONID");
        if (jsid != null) {
            return spec.header(HttpHeaders.COOKIE, "JSESSIONID=" + jsid);
        }
        return spec;
    }

    // ===== Login =====
    public AuthResult login(LoginRequest req, HttpSession session) {
        var spec = backend.post()
                .uri("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req);
        var resp = withSessionCookie(spec, session)
                .retrieve()
                .toEntity(AuthResult.class);
        storeBackendSessionCookie(resp, session);
        return resp.getBody();
    }

    // ===== Register =====
    public AuthResult register(RegisterRequest req, HttpSession session) {
        var spec = backend.post()
                .uri("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req);
        var resp = withSessionCookie(spec, session)
                .retrieve()
                .toEntity(AuthResult.class);
        storeBackendSessionCookie(resp, session);
        return resp.getBody();
    }

    // ===== Logout (invalidate di BE, bersihkan penanda di FE) =====
    public void logout(HttpSession session) {
        var spec = backend.post().uri("/auth/logout");
        withSessionCookie(spec, session).retrieve().toBodilessEntity();
        session.removeAttribute("BE_JSESSIONID");
        session.removeAttribute("JSESSIONID");
    }
}

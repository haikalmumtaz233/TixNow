package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.dto.auth.RegisterRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthApiService {

    private final RestClient backend;

    private void storeBackendSessionCookie(ResponseEntity<?> resp, HttpSession session) {
        String setCookie = resp.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
        if (setCookie != null && setCookie.contains("JSESSIONID")) {
            String jsid = null;
            for (String part : setCookie.split(";")) {
                String p = part.trim();
                if (p.startsWith("JSESSIONID=")) {
                    jsid = p.substring("JSESSIONID=".length());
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
        if (jsid != null)
            return spec.header(HttpHeaders.COOKIE, "JSESSIONID=" + jsid);
        return spec;
    }

    public AuthResult login(LoginRequest req, HttpSession session) {
        String email = req.getUserEmail();
        if (email == null || email.isBlank())
            email = req.getEmail();
        Map<String, Object> payload = new HashMap<>();
        payload.put("userEmail", email);
        payload.put("password", req.getPassword());
        var spec = backend.post().uri("/auth/login").contentType(MediaType.APPLICATION_JSON).body(payload);
        var resp = withSessionCookie(spec, session).retrieve().toEntity(AuthResult.class);
        storeBackendSessionCookie(resp, session);
        return resp.getBody();
    }

    public AuthResult adminLoginRaw(String email, String password, HttpSession session) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userEmail", email);
        payload.put("password", password);
        var spec = backend.post().uri("/auth/login").contentType(MediaType.APPLICATION_JSON).body(payload);
        var resp = withSessionCookie(spec, session).retrieve().toEntity(AuthResult.class);
        storeBackendSessionCookie(resp, session);
        return resp.getBody();
    }

    public AuthResult me(HttpSession session) {
        var spec = backend.get().uri("/auth/me");
        var resp = withSessionCookie(spec, session).retrieve().toEntity(AuthResult.class);
        return resp.getBody();
    }

    public Map<String, Object> meRaw(HttpSession session) {
        var spec = backend.get().uri("/auth/me");
        return withSessionCookie(spec, session).retrieve().body(new ParameterizedTypeReference<Map<String, Object>>() {
        });
    }

    public AuthResult register(RegisterRequest req, HttpSession session) {
        var spec = backend.post().uri("/auth/register").contentType(MediaType.APPLICATION_JSON).body(req);
        var resp = withSessionCookie(spec, session).retrieve().toEntity(AuthResult.class);
        storeBackendSessionCookie(resp, session);
        return resp.getBody();
    }

    public void logout(HttpSession session) {
        var spec = backend.post().uri("/auth/logout");
        withSessionCookie(spec, session).retrieve().toBodilessEntity();
        session.removeAttribute("BE_JSESSIONID");
        session.removeAttribute("JSESSIONID");
        session.removeAttribute("FE_USER");
    }
}

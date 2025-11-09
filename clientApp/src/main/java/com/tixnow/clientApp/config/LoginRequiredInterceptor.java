package com.tixnow.clientApp.config;

import com.tixnow.clientApp.dto.auth.AuthResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginRequiredInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(false);
        AuthResult user = (session == null) ? null : (AuthResult) session.getAttribute("FE_USER");
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}

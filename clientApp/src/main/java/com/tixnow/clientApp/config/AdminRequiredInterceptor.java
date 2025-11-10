package com.tixnow.clientApp.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import java.lang.reflect.Method;
import java.util.Map;

public class AdminRequiredInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("/admin/login?next=" + req.getRequestURI());
            return false;
        }
        Object feUser = session.getAttribute("FE_USER");
        String role = null;
        if (feUser instanceof Map<?, ?> m) {
            Object r = m.get("role");
            role = r == null ? null : String.valueOf(r);
        } else if (feUser != null) {
            try {
                Method getter = feUser.getClass().getMethod("getRole");
                Object r = getter.invoke(feUser);
                role = r == null ? null : String.valueOf(r);
            } catch (Exception ignored) {
            }
        }
        if (role == null) {
            Object s = session.getAttribute("USER_ROLE");
            role = s == null ? null : String.valueOf(s);
        }
        if (!"ADMIN".equalsIgnoreCase(role)) {
            res.sendRedirect("/admin/login?forbidden=1");
            return false;
        }
        return true;
    }
}

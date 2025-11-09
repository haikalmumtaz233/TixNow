// ===== src/main/java/com/tixnow/clientApp/config/LoginRequiredInterceptor.java
package com.tixnow.clientApp.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginRequiredInterceptor implements HandlerInterceptor {

    // ===== PreHandle
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(false);
        Object user = (session != null) ? session.getAttribute("FE_USER") : null;
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}

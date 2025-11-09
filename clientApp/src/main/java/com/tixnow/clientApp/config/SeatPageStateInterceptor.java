// ===== src/main/java/com/tixnow/clientApp/config/SeatPageStateInterceptor.java
package com.tixnow.clientApp.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class SeatPageStateInterceptor implements HandlerInterceptor {

    // ===== PreHandle
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String scheduleIdStr = request.getParameter("scheduleId");
        if (StringUtils.hasText(scheduleIdStr) && !"null".equalsIgnoreCase(scheduleIdStr)
                && !"undefined".equalsIgnoreCase(scheduleIdStr)) {
            try {
                Long scheduleId = Long.valueOf(scheduleIdStr.trim());
                HttpSession session = request.getSession();
                session.setAttribute("ACTIVE_SCHEDULE", scheduleId);
            } catch (NumberFormatException ignored) {
            }
        }
        return true;
    }
}

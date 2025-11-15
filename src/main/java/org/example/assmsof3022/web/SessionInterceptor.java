package org.example.assmsof3022.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class SessionInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession s = request.getSession(false);
        boolean logged = (s != null && s.getAttribute("student") != null);
        String uri = request.getRequestURI();

        if (!logged) {
//            if (uri.startsWith("/api/")) {
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                response.setContentType("application/json");
//                response.getWriter().write("{\"error\":\"unauthorized\"}");
//                return false;
//            }
            String qs = request.getQueryString();
            String full = uri + (qs != null ? ("?" + qs) : "");
            response.sendRedirect("/login?redirect=" + java.net.URLEncoder.encode(full, "UTF-8"));
            return false;
        }
        return true;
    }
}
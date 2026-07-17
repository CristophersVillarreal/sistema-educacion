package com.eduonline.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        String rutaDestino = "/login?error";

        for (GrantedAuthority authority : authentication.getAuthorities()) {

            String rol = authority.getAuthority();

            if (rol.equals("ROLE_ADMIN")) {
                rutaDestino = "/admin/dashboard";
                break;
            }

            if (rol.equals("ROLE_DOCENTE")) {
                rutaDestino = "/docente/dashboard";
                break;
            }

            if (rol.equals("ROLE_ALUMNO")) {
                rutaDestino = "/alumno/dashboard";
                break;
            }
        }

        response.sendRedirect(rutaDestino);
    }
}
package com.eduonline.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.eduonline.entity.Usuario;
import com.eduonline.service.UsuarioService;

@ControllerAdvice
public class GlobalModelController {

    private final UsuarioService usuarioService;

    public GlobalModelController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @ModelAttribute("usuarioSesion")
    public Usuario agregarUsuarioSesion(
            Authentication authentication) {

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication
                    instanceof AnonymousAuthenticationToken) {

            return null;
        }

        try {

            return usuarioService.obtenerPorCodigo(
                    authentication.getName()
            );

        } catch (Exception e) {

            return null;
        }
    }

    @ModelAttribute("nombreRolSesion")
    public String agregarNombreRol(
            Authentication authentication) {

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication
                    instanceof AnonymousAuthenticationToken) {

            return "";
        }

        return authentication.getAuthorities()
                .stream()
                .findFirst()
                .map(authority -> convertirRol(
                        authority.getAuthority()
                ))
                .orElse("Usuario");
    }

    private String convertirRol(String rol) {

        if ("ROLE_ADMIN".equals(rol)) {
            return "Administrador";
        }

        if ("ROLE_DOCENTE".equals(rol)) {
            return "Docente";
        }

        if ("ROLE_ALUMNO".equals(rol)) {
            return "Alumno";
        }

        return "Usuario";
    }
}
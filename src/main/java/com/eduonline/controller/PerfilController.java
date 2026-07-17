package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.eduonline.entity.Usuario;
import com.eduonline.service.UsuarioService;

@Controller
public class PerfilController {

    private final UsuarioService usuarioService;

    public PerfilController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/admin/perfil")
    public String perfilAdmin(
            Authentication authentication,
            Model model) {

        cargarPerfil(authentication, model);
        model.addAttribute("paginaActiva", "perfil");

        return "admin/perfil";
    }

    @GetMapping("/docente/perfil")
    public String perfilDocente(
            Authentication authentication,
            Model model) {

        cargarPerfil(authentication, model);
        model.addAttribute("paginaActiva", "perfil");

        return "docente/perfil";
    }

    @GetMapping("/alumno/perfil")
    public String perfilAlumno(
            Authentication authentication,
            Model model) {

        cargarPerfil(authentication, model);
        model.addAttribute("paginaActiva", "perfil");

        return "alumno/perfil";
    }

    @PostMapping("/perfil/actualizar")
    public String actualizarPerfil(
            Authentication authentication,
            @RequestParam(required = false) String telefono,
            @RequestParam(required = false) String fotoPerfilUrl) {

        usuarioService.actualizarPerfil(
                authentication.getName(),
                telefono,
                fotoPerfilUrl
        );

        return redirigirSegunRol(authentication, "actualizado");
    }

    @PostMapping("/perfil/password")
    public String cambiarPassword(
            Authentication authentication,
            @RequestParam String passwordActual,
            @RequestParam String passwordNueva,
            @RequestParam String confirmarPassword) {

        if (!passwordNueva.equals(confirmarPassword)) {
            return redirigirSegunRol(
                    authentication,
                    "passwordNoCoincide"
            );
        }

        try {

            usuarioService.cambiarPassword(
                    authentication.getName(),
                    passwordActual,
                    passwordNueva
            );

        } catch (IllegalArgumentException e) {

            return redirigirSegunRol(
                    authentication,
                    "passwordIncorrecta"
            );
        }

        return redirigirSegunRol(
                authentication,
                "passwordActualizada"
        );
    }

    private void cargarPerfil(
            Authentication authentication,
            Model model) {

        Usuario usuario = usuarioService.obtenerPorCodigo(
                authentication.getName()
        );

        model.addAttribute("usuario", usuario);
    }

    private String redirigirSegunRol(
            Authentication authentication,
            String parametro) {

        boolean admin = authentication.getAuthorities()
                .stream()
                .anyMatch(a ->
                        a.getAuthority().equals("ROLE_ADMIN"));

        if (admin) {
            return "redirect:/admin/perfil?" + parametro;
        }

        boolean docente = authentication.getAuthorities()
                .stream()
                .anyMatch(a ->
                        a.getAuthority().equals("ROLE_DOCENTE"));

        if (docente) {
            return "redirect:/docente/perfil?" + parametro;
        }

        return "redirect:/alumno/perfil?" + parametro;
    }
}
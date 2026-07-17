package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/inicio")
    public String inicio(
            Authentication authentication) {

        if (authentication == null) {

            return "redirect:/login";
        }

        if (authentication.getAuthorities()
                .stream()
                .anyMatch(a ->
                        a.getAuthority()
                                .equals("ROLE_ADMIN"))) {

            return "redirect:/admin/dashboard";
        }

        if (authentication.getAuthorities()
                .stream()
                .anyMatch(a ->
                        a.getAuthority()
                                .equals("ROLE_DOCENTE"))) {

            return "redirect:/docente/dashboard";
        }

        return "redirect:/alumno/dashboard";
    }
}
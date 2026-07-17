package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.AlumnoDashboardService;

@Controller
public class AlumnoController {

    private final AlumnoDashboardService alumnoDashboardService;

    public AlumnoController(
            AlumnoDashboardService alumnoDashboardService) {

        this.alumnoDashboardService = alumnoDashboardService;
    }

    @GetMapping("/alumno/dashboard")
    public String dashboardAlumno(
            Authentication authentication,
            Model model) {

        String codigoAlumno = authentication.getName();

        model.addAttribute(
                "totalCursos",
                alumnoDashboardService.totalCursos(codigoAlumno)
        );

        model.addAttribute(
                "cursosCompletados",
                alumnoDashboardService.cursosCompletados(codigoAlumno)
        );

        model.addAttribute(
                "cursosEnProgreso",
                alumnoDashboardService.cursosEnProgreso(codigoAlumno)
        );

        model.addAttribute(
                "totalCertificados",
                alumnoDashboardService.totalCertificados(codigoAlumno)
        );

        model.addAttribute(
                "continuarAprendiendo",
                alumnoDashboardService.continuarAprendiendo(codigoAlumno)
        );

        model.addAttribute("paginaActiva", "dashboard");

        return "alumno/dashboard";
    }
}
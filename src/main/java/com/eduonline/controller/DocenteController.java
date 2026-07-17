package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.DocenteDashboardService;

@Controller
public class DocenteController {

    private final DocenteDashboardService docenteDashboardService;

    public DocenteController(
            DocenteDashboardService docenteDashboardService) {

        this.docenteDashboardService = docenteDashboardService;
    }

    @GetMapping("/docente/dashboard")
    public String dashboardDocente(
            Authentication authentication,
            Model model) {

        String codigoDocente = authentication.getName();

        model.addAttribute(
                "totalCursos",
                docenteDashboardService.totalCursos(codigoDocente)
        );

        model.addAttribute(
                "cursosAprobados",
                docenteDashboardService.cursosAprobados(codigoDocente)
        );

        model.addAttribute(
                "cursosPendientes",
                docenteDashboardService.cursosPendientes(codigoDocente)
        );

        model.addAttribute(
                "totalMatriculas",
                docenteDashboardService.totalMatriculas(codigoDocente)
        );

        model.addAttribute(
                "cursosRecientes",
                docenteDashboardService.cursosRecientes(codigoDocente)
        );

        model.addAttribute("paginaActiva", "dashboard");

        return "docente/dashboard";
    }
}
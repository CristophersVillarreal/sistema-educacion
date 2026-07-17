package com.eduonline.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.DashboardService;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    @GetMapping("/admin/dashboard")
    public String dashboardAdmin(Model model) {

        model.addAttribute(
                "dashboard",
                dashboardService.obtenerDashboard()
        );

        model.addAttribute(
                "cursosRecientes",
                dashboardService.obtenerCursosRecientes()
        );

        model.addAttribute(
                "actividadesRecientes",
                dashboardService.obtenerActividadesRecientes()
        );

        model.addAttribute(
                "paginaActiva",
                "dashboard"
        );

        return "admin/dashboard";
    }
}
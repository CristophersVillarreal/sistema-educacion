package com.eduonline.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.ReporteService;

@Controller
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/admin/reportes")
    public String verReportes(Model model) {

        model.addAttribute(
                "reporte",
                reporteService.obtenerEstadisticas()
        );

        model.addAttribute("paginaActiva", "reportes");

        return "admin/reportes/index";
    }
}
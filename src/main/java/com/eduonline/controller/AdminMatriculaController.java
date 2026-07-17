package com.eduonline.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.MatriculaService;

@Controller
public class AdminMatriculaController {

    private final MatriculaService matriculaService;

    public AdminMatriculaController(
            MatriculaService matriculaService) {

        this.matriculaService = matriculaService;
    }

    @GetMapping("/admin/matriculas")
    public String listarMatriculas(Model model) {

        model.addAttribute(
                "matriculas",
                matriculaService.listarTodas()
        );

        model.addAttribute(
                "paginaActiva",
                "matriculas"
        );

        return "admin/matriculas/lista";
    }
}
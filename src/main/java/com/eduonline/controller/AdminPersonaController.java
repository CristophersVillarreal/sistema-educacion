package com.eduonline.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.service.UsuarioService;

@Controller
public class AdminPersonaController {

    private final UsuarioService usuarioService;

    public AdminPersonaController(
            UsuarioService usuarioService) {

        this.usuarioService = usuarioService;
    }

    @GetMapping("/admin/docentes")
    public String listarDocentes(Model model) {

        model.addAttribute(
                "personas",
                usuarioService.listarPorRol("ROLE_DOCENTE")
        );

        model.addAttribute("titulo", "Gestión de Docentes");
        model.addAttribute(
                "descripcion",
                "Consulta los docentes registrados en EduOnline."
        );

        model.addAttribute("paginaActiva", "docentes");

        return "admin/personas/lista";
    }

    @GetMapping("/admin/alumnos")
    public String listarAlumnos(Model model) {

        model.addAttribute(
                "personas",
                usuarioService.listarPorRol("ROLE_ALUMNO")
        );

        model.addAttribute("titulo", "Gestión de Alumnos");
        model.addAttribute(
                "descripcion",
                "Consulta los alumnos registrados en EduOnline."
        );

        model.addAttribute("paginaActiva", "alumnos");

        return "admin/personas/lista";
    }
}
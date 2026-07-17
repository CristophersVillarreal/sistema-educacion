package com.eduonline.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Curso;
import com.eduonline.service.CursoService;

@Controller
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping("/admin/cursos")
    public String listarCursos(Model model) {

        model.addAttribute("cursos", cursoService.listarCursos());
        model.addAttribute("paginaActiva", "cursos");

        return "admin/cursos/lista";
    }

    @GetMapping("/admin/cursos/ver/{id}")
    public String verCurso(
            @PathVariable("id") Integer idCurso,
            Model model) {

        Curso curso = cursoService.buscarPorId(idCurso);

        model.addAttribute("curso", curso);
        model.addAttribute("paginaActiva", "cursos");

        return "admin/cursos/detalle";
    }

    @PostMapping("/admin/cursos/aprobar/{id}")
    public String aprobarCurso(
            @PathVariable("id") Integer idCurso) {

        cursoService.cambiarEstado(idCurso, "APROBADO");

        return "redirect:/admin/cursos?aprobado";
    }

    @PostMapping("/admin/cursos/rechazar/{id}")
    public String rechazarCurso(
            @PathVariable("id") Integer idCurso) {

        cursoService.cambiarEstado(idCurso, "RECHAZADO");

        return "redirect:/admin/cursos?rechazado";
    }
}
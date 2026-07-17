package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduonline.entity.Curso;
import com.eduonline.service.CursoService;
import com.eduonline.service.MatriculaService;

@Controller
public class DocenteAlumnoController {

    private final CursoService cursoService;
    private final MatriculaService matriculaService;

    public DocenteAlumnoController(
            CursoService cursoService,
            MatriculaService matriculaService) {

        this.cursoService = cursoService;
        this.matriculaService = matriculaService;
    }

    @GetMapping("/docente/cursos/{idCurso}/alumnos")
    public String listarAlumnos(
            @PathVariable Integer idCurso,
            Authentication authentication,
            Model model) {

        Curso curso = cursoService.buscarPorId(idCurso);

        if (curso.getDocente() == null
                || !curso.getDocente().getCodigo()
                        .equals(authentication.getName())) {

            throw new IllegalArgumentException(
                    "No tienes permiso para consultar este curso"
            );
        }

        model.addAttribute("curso", curso);

        model.addAttribute(
                "matriculas",
                matriculaService.listarPorCurso(idCurso)
        );

        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/alumnos";
    }
}
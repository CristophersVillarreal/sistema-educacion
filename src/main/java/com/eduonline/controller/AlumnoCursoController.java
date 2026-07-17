package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Curso;
import com.eduonline.entity.Matricula;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.CursoRepository;
import com.eduonline.repository.UsuarioRepository;
import com.eduonline.service.CursoService;
import com.eduonline.service.MaterialService;
import com.eduonline.service.MatriculaService;
import com.eduonline.service.ModuloService;

@Controller
public class AlumnoCursoController {

    private final CursoRepository cursoRepository;
    private final CursoService cursoService;
    private final UsuarioRepository usuarioRepository;
    private final MatriculaService matriculaService;
    private final ModuloService moduloService;
    private final MaterialService materialService;

    public AlumnoCursoController(
            CursoRepository cursoRepository,
            CursoService cursoService,
            UsuarioRepository usuarioRepository,
            MatriculaService matriculaService,
            ModuloService moduloService,
            MaterialService materialService) {

        this.cursoRepository = cursoRepository;
        this.cursoService = cursoService;
        this.usuarioRepository = usuarioRepository;
        this.matriculaService = matriculaService;
        this.moduloService = moduloService;
        this.materialService = materialService;
    }

    @GetMapping("/alumno/cursos/explorar")
    public String explorarCursos(
            Authentication authentication,
            Model model) {

        String codigoAlumno = authentication.getName();

        model.addAttribute(
                "cursos",
                cursoRepository
                        .findByEstadoOrderByFechaCreacionDesc(
                                "APROBADO"
                        )
        );

        model.addAttribute(
                "matriculas",
                matriculaService.listarPorAlumno(codigoAlumno)
        );

        model.addAttribute("paginaActiva", "explorar");

        return "alumno/cursos/explorar";
    }

    @PostMapping("/alumno/cursos/matricular/{idCurso}")
    public String matricularse(
            @PathVariable Integer idCurso,
            Authentication authentication) {

        String codigoAlumno = authentication.getName();

        Usuario alumno = usuarioRepository.findById(codigoAlumno)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Alumno no encontrado"
                        ));

        Curso curso = cursoService.buscarPorId(idCurso);

        if (!"APROBADO".equals(curso.getEstado())) {

            throw new IllegalArgumentException(
                    "El curso todavía no está aprobado"
            );
        }

        if (matriculaService.alumnoEstaMatriculado(
                codigoAlumno,
                idCurso)) {

            return "redirect:/alumno/cursos/explorar?existente";
        }

        matriculaService.matricularAlumno(alumno, curso);

        return "redirect:/alumno/cursos/explorar?matriculado";
    }

    @GetMapping("/alumno/cursos")
    public String misCursos(
            Authentication authentication,
            Model model) {

        model.addAttribute(
                "matriculas",
                matriculaService.listarPorAlumno(
                        authentication.getName()
                )
        );

        model.addAttribute("paginaActiva", "misCursos");

        return "alumno/cursos/mis-cursos";
    }

    @GetMapping("/alumno/cursos/{idCurso}")
    public String verCurso(
            @PathVariable Integer idCurso,
            Authentication authentication,
            Model model) {

        String codigoAlumno = authentication.getName();

        Matricula matricula =
                matriculaService.buscarMatricula(
                        codigoAlumno,
                        idCurso
                );

        Curso curso = matricula.getCurso();

        model.addAttribute("curso", curso);
        model.addAttribute("matricula", matricula);

        model.addAttribute(
                "modulos",
                moduloService.listarPorCurso(idCurso)
        );

        model.addAttribute("paginaActiva", "misCursos");

        return "alumno/cursos/detalle";
    }

    @GetMapping(
        "/alumno/cursos/{idCurso}/modulos/{idModulo}/materiales"
    )
    public String verMateriales(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            Authentication authentication,
            Model model) {

        matriculaService.buscarMatricula(
                authentication.getName(),
                idCurso
        );

        model.addAttribute(
                "curso",
                cursoService.buscarPorId(idCurso)
        );

        model.addAttribute(
                "modulo",
                moduloService.buscarPorId(idModulo)
        );

        model.addAttribute(
                "materiales",
                materialService.listarPorModulo(idModulo)
        );

        model.addAttribute("paginaActiva", "misCursos");

        return "alumno/cursos/materiales";
    }
}
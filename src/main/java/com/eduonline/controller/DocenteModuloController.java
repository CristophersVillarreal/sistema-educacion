package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Curso;
import com.eduonline.entity.Modulo;
import com.eduonline.service.CursoService;
import com.eduonline.service.ModuloService;

@Controller
public class DocenteModuloController {

    private final CursoService cursoService;
    private final ModuloService moduloService;

    public DocenteModuloController(
            CursoService cursoService,
            ModuloService moduloService) {

        this.cursoService = cursoService;
        this.moduloService = moduloService;
    }

    @GetMapping("/docente/cursos/{idCurso}/modulos")
    public String listarModulos(
            @PathVariable Integer idCurso,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        model.addAttribute("curso", curso);

        model.addAttribute(
                "modulos",
                moduloService.listarPorCurso(idCurso)
        );

        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/lista";
    }

    @GetMapping("/docente/cursos/{idCurso}/modulos/nuevo")
    public String nuevoModulo(
            @PathVariable Integer idCurso,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = new Modulo();
        modulo.setCurso(curso);

        model.addAttribute("curso", curso);
        model.addAttribute("modulo", modulo);
        model.addAttribute("modoEdicion", false);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/formulario";
    }

    @GetMapping(
        "/docente/cursos/{idCurso}/modulos/editar/{idModulo}"
    )
    public String editarModulo(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = moduloService.buscarPorId(idModulo);

        validarModuloDelCurso(modulo, idCurso);

        model.addAttribute("curso", curso);
        model.addAttribute("modulo", modulo);
        model.addAttribute("modoEdicion", true);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/formulario";
    }

    @PostMapping(
        "/docente/cursos/{idCurso}/modulos/guardar"
    )
    public String guardarModulo(
            @PathVariable Integer idCurso,
            Modulo datosFormulario,
            Authentication authentication) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo;

        if (datosFormulario.getIdModulo() == null) {

            modulo = new Modulo();

        } else {

            modulo = moduloService.buscarPorId(
                    datosFormulario.getIdModulo()
            );

            validarModuloDelCurso(modulo, idCurso);
        }

        modulo.setTituloModulo(
                datosFormulario.getTituloModulo()
        );

        modulo.setDescripcionModulo(
                datosFormulario.getDescripcionModulo()
        );

        modulo.setOrden(datosFormulario.getOrden());
        modulo.setCurso(curso);

        moduloService.guardar(modulo);

        return "redirect:/docente/cursos/"
                + idCurso
                + "/modulos?guardado";
    }

    private Curso obtenerCursoDelDocente(
            Integer idCurso,
            String codigoDocente) {

        Curso curso = cursoService.buscarPorId(idCurso);

        if (curso.getDocente() == null
                || !curso.getDocente()
                         .getCodigo()
                         .equals(codigoDocente)) {

            throw new IllegalArgumentException(
                    "No tienes permiso para gestionar este curso"
            );
        }

        return curso;
    }

    private void validarModuloDelCurso(
            Modulo modulo,
            Integer idCurso) {

        if (modulo.getCurso() == null
                || !modulo.getCurso()
                          .getIdCurso()
                          .equals(idCurso)) {

            throw new IllegalArgumentException(
                    "El módulo no pertenece al curso seleccionado"
            );
        }
    }
}
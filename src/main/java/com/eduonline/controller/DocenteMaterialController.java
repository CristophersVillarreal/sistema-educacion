package com.eduonline.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Curso;
import com.eduonline.entity.Material;
import com.eduonline.entity.Modulo;
import com.eduonline.service.CursoService;
import com.eduonline.service.MaterialService;
import com.eduonline.service.ModuloService;

@Controller
public class DocenteMaterialController {

    private final CursoService cursoService;
    private final ModuloService moduloService;
    private final MaterialService materialService;

    public DocenteMaterialController(
            CursoService cursoService,
            ModuloService moduloService,
            MaterialService materialService) {

        this.cursoService = cursoService;
        this.moduloService = moduloService;
        this.materialService = materialService;
    }

    @GetMapping(
        "/docente/cursos/{idCurso}/modulos/{idModulo}/materiales"
    )
    public String listarMateriales(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = obtenerModuloDelCurso(idModulo, idCurso);

        model.addAttribute("curso", curso);
        model.addAttribute("modulo", modulo);

        model.addAttribute(
                "materiales",
                materialService.listarPorModulo(idModulo)
        );

        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/materiales/lista";
    }

    @GetMapping(
        "/docente/cursos/{idCurso}/modulos/{idModulo}/materiales/nuevo"
    )
    public String nuevoMaterial(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = obtenerModuloDelCurso(idModulo, idCurso);

        Material material = new Material();
        material.setModulo(modulo);

        model.addAttribute("curso", curso);
        model.addAttribute("modulo", modulo);
        model.addAttribute("material", material);
        model.addAttribute("modoEdicion", false);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/materiales/formulario";
    }

    @GetMapping(
        "/docente/cursos/{idCurso}/modulos/{idModulo}/materiales/editar/{idMaterial}"
    )
    public String editarMaterial(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            @PathVariable Integer idMaterial,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = obtenerModuloDelCurso(idModulo, idCurso);

        Material material = materialService.buscarPorId(idMaterial);

        validarMaterialDelModulo(material, idModulo);

        model.addAttribute("curso", curso);
        model.addAttribute("modulo", modulo);
        model.addAttribute("material", material);
        model.addAttribute("modoEdicion", true);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/modulos/materiales/formulario";
    }

    @PostMapping(
        "/docente/cursos/{idCurso}/modulos/{idModulo}/materiales/guardar"
    )
    public String guardarMaterial(
            @PathVariable Integer idCurso,
            @PathVariable Integer idModulo,
            Material datosFormulario,
            Authentication authentication) {

        obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        Modulo modulo = obtenerModuloDelCurso(idModulo, idCurso);

        Material material;

        if (datosFormulario.getIdMaterial() == null) {

            material = new Material();

        } else {

            material = materialService.buscarPorId(
                    datosFormulario.getIdMaterial()
            );

            validarMaterialDelModulo(material, idModulo);
        }

        material.setTituloMaterial(
                datosFormulario.getTituloMaterial()
        );

        material.setTipo(datosFormulario.getTipo());

        material.setArchivoUrl(datosFormulario.getArchivoUrl());

        material.setModulo(modulo);

        materialService.guardar(material);

        return "redirect:/docente/cursos/"
                + idCurso
                + "/modulos/"
                + idModulo
                + "/materiales?guardado";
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

    private Modulo obtenerModuloDelCurso(
            Integer idModulo,
            Integer idCurso) {

        Modulo modulo = moduloService.buscarPorId(idModulo);

        if (modulo.getCurso() == null
                || !modulo.getCurso()
                          .getIdCurso()
                          .equals(idCurso)) {

            throw new IllegalArgumentException(
                    "El módulo no pertenece al curso"
            );
        }

        return modulo;
    }

    private void validarMaterialDelModulo(
            Material material,
            Integer idModulo) {

        if (material.getModulo() == null
                || !material.getModulo()
                            .getIdModulo()
                            .equals(idModulo)) {

            throw new IllegalArgumentException(
                    "El material no pertenece al módulo"
            );
        }
    }
}
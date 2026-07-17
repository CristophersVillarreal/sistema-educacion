package com.eduonline.controller;

import java.time.LocalDateTime;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.eduonline.entity.Categoria;
import com.eduonline.entity.Curso;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.CategoriaRepository;
import com.eduonline.repository.UsuarioRepository;
import com.eduonline.service.CursoService;

@Controller
public class DocenteCursoController {

    private final CursoService cursoService;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;

    public DocenteCursoController(
            CursoService cursoService,
            CategoriaRepository categoriaRepository,
            UsuarioRepository usuarioRepository) {

        this.cursoService = cursoService;
        this.categoriaRepository = categoriaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/docente/cursos")
    public String listarMisCursos(
            Authentication authentication,
            Model model) {

        String codigoDocente = authentication.getName();

        model.addAttribute(
                "cursos",
                cursoService.listarCursosPorDocente(codigoDocente)
        );

        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/lista";
    }

@GetMapping("/docente/cursos/nuevo")
public String nuevoCurso(Model model) {

    Curso curso = new Curso();
    curso.setEstado("PENDIENTE");

    model.addAttribute("curso", curso);
    model.addAttribute(
            "categorias",
            categoriaRepository.findAll()
    );

    model.addAttribute("modoEdicion", false);

    // Esta línea marca Crear Curso en el sidebar
    model.addAttribute(
            "paginaActiva",
            "crearCurso"
    );

    return "docente/cursos/formulario";
}

    @GetMapping("/docente/cursos/editar/{id}")
    public String editarCurso(
            @PathVariable("id") Integer idCurso,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        model.addAttribute("curso", curso);
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("modoEdicion", true);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/formulario";
    }

    @GetMapping("/docente/cursos/ver/{id}")
    public String verCurso(
            @PathVariable("id") Integer idCurso,
            Authentication authentication,
            Model model) {

        Curso curso = obtenerCursoDelDocente(
                idCurso,
                authentication.getName()
        );

        model.addAttribute("curso", curso);
        model.addAttribute("paginaActiva", "cursos");

        return "docente/cursos/detalle";
    }

    @PostMapping("/docente/cursos/guardar")
    public String guardarCurso(
            Curso datosFormulario,
            @RequestParam("idCategoria") Integer idCategoria,
            Authentication authentication) {

        String codigoDocente = authentication.getName();

        Usuario docente = usuarioRepository.findById(codigoDocente)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Docente no encontrado"
                        ));

        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Categoría no encontrada"
                        ));

        Curso curso;

        if (datosFormulario.getIdCurso() == null) {

            curso = new Curso();
            curso.setFechaCreacion(LocalDateTime.now());

        } else {

            curso = obtenerCursoDelDocente(
                    datosFormulario.getIdCurso(),
                    codigoDocente
            );
        }

        curso.setTitulo(datosFormulario.getTitulo());
        curso.setDescripcion(datosFormulario.getDescripcion());
        curso.setImagenPortadaUrl(
                datosFormulario.getImagenPortadaUrl()
        );

        curso.setCategoria(categoria);
        curso.setDocente(docente);

        /*
         * Todo curso nuevo o editado vuelve a PENDIENTE
         * para que el administrador lo revise.
         */
        curso.setEstado("PENDIENTE");

        cursoService.guardarCurso(curso);

        return "redirect:/docente/cursos?guardado";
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
                    "No tienes permiso para acceder a este curso"
            );
        }

        return curso;
    }
}
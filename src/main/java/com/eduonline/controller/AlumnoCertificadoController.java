package com.eduonline.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Certificado;
import com.eduonline.entity.Curso;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.UsuarioRepository;
import com.eduonline.service.CertificadoService;
import com.eduonline.service.CursoService;
import com.eduonline.service.MatriculaService;

@Controller
public class AlumnoCertificadoController {

    private final CertificadoService certificadoService;
    private final MatriculaService matriculaService;
    private final CursoService cursoService;
    private final UsuarioRepository usuarioRepository;

    public AlumnoCertificadoController(
            CertificadoService certificadoService,
            MatriculaService matriculaService,
            CursoService cursoService,
            UsuarioRepository usuarioRepository) {

        this.certificadoService = certificadoService;
        this.matriculaService = matriculaService;
        this.cursoService = cursoService;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/alumno/cursos/{idCurso}/completar")
    public String completarCurso(
            @PathVariable Integer idCurso,
            Authentication authentication) {

        String codigoAlumno = authentication.getName();

        matriculaService.completarCurso(
                codigoAlumno,
                idCurso
        );

        Usuario alumno = usuarioRepository
                .findById(codigoAlumno)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Alumno no encontrado"
                        ));

        Curso curso = cursoService.buscarPorId(idCurso);

        certificadoService.generarCertificado(
                alumno,
                curso
        );

        return "redirect:/alumno/cursos/"
                + idCurso
                + "?completado";
    }

    @GetMapping("/alumno/certificados")
    public String listarCertificados(
            Authentication authentication,
            Model model) {

        model.addAttribute(
                "certificados",
                certificadoService.listarPorAlumno(
                        authentication.getName()
                )
        );

        model.addAttribute(
                "paginaActiva",
                "certificados"
        );

        return "alumno/certificados/lista";
    }

    @GetMapping("/alumno/certificados/{idCertificado}")
    public String verCertificado(
            @PathVariable Integer idCertificado,
            Authentication authentication,
            Model model) {

        Certificado certificado =
                certificadoService
                        .buscarCertificadoDelAlumno(
                                idCertificado,
                                authentication.getName()
                        );

        model.addAttribute(
                "certificado",
                certificado
        );

        model.addAttribute(
                "paginaActiva",
                "certificados"
        );

        return "alumno/certificados/detalle";
    }

    @GetMapping(
        "/alumno/certificados/{idCertificado}/pdf"
    )
    public ResponseEntity<byte[]> descargarCertificado(
            @PathVariable Integer idCertificado,
            Authentication authentication)
            throws IOException {

        Certificado certificado =
                certificadoService
                        .buscarCertificadoDelAlumno(
                                idCertificado,
                                authentication.getName()
                        );

        byte[] pdf =
                certificadoService.generarPdf(
                        certificado
                );

        String nombreCurso =
                certificado.getCurso()
                        .getTitulo()
                        .replaceAll(
                                "[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+",
                                "_"
                        );

        String nombreArchivo =
                "certificado_"
                + nombreCurso
                + ".pdf";

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_PDF
        );

        headers.setContentDisposition(
                ContentDisposition
                        .attachment()
                        .filename(
                                nombreArchivo,
                                StandardCharsets.UTF_8
                        )
                        .build()
        );

        headers.setContentLength(pdf.length);

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(pdf);
    }
}
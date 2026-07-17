package com.eduonline.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.eduonline.repository.CertificadoRepository;
import com.eduonline.repository.CursoRepository;
import com.eduonline.repository.MatriculaRepository;
import com.eduonline.repository.UsuarioRepository;

@Service
public class ReporteService {

    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final CertificadoRepository certificadoRepository;

    public ReporteService(
            UsuarioRepository usuarioRepository,
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository,
            CertificadoRepository certificadoRepository) {

        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.certificadoRepository = certificadoRepository;
    }

    public Map<String, Long> obtenerEstadisticas() {

        Map<String, Long> datos = new HashMap<>();

        datos.put("totalUsuarios", usuarioRepository.count());

        datos.put(
                "totalDocentes",
                usuarioRepository.countByRole_NombreRol("ROLE_DOCENTE")
        );

        datos.put(
                "totalAlumnos",
                usuarioRepository.countByRole_NombreRol("ROLE_ALUMNO")
        );

        datos.put("totalCursos", cursoRepository.count());

        datos.put(
                "cursosAprobados",
                cursoRepository.countByEstado("APROBADO")
        );

        datos.put(
                "cursosPendientes",
                cursoRepository.countByEstado("PENDIENTE")
        );

        datos.put(
                "cursosRechazados",
                cursoRepository.countByEstado("RECHAZADO")
        );

        datos.put(
                "totalMatriculas",
                matriculaRepository.count()
        );

        datos.put(
                "cursosCompletados",
                matriculaRepository.countByCompletadoTrue()
        );

        datos.put(
                "cursosEnProgreso",
                matriculaRepository.countByCompletadoFalse()
        );

        datos.put(
                "certificadosEmitidos",
                certificadoRepository.count()
        );

        return datos;
    }
}
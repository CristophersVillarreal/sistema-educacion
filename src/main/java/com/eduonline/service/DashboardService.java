package com.eduonline.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.dto.ActividadRecienteDTO;
import com.eduonline.dto.DashboardDTO;
import com.eduonline.entity.Certificado;
import com.eduonline.entity.Curso;
import com.eduonline.entity.Matricula;
import com.eduonline.repository.CertificadoRepository;
import com.eduonline.repository.CursoRepository;
import com.eduonline.repository.MatriculaRepository;
import com.eduonline.repository.UsuarioRepository;

@Service
public class DashboardService {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;
    private final MatriculaRepository matriculaRepository;
    private final CertificadoRepository certificadoRepository;

    public DashboardService(
            CursoRepository cursoRepository,
            UsuarioRepository usuarioRepository,
            MatriculaRepository matriculaRepository,
            CertificadoRepository certificadoRepository) {

        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
        this.matriculaRepository = matriculaRepository;
        this.certificadoRepository = certificadoRepository;
    }

    public DashboardDTO obtenerDashboard() {

        DashboardDTO dashboard = new DashboardDTO();

        dashboard.setTotalCursos(
                cursoRepository.count()
        );

        dashboard.setTotalMatriculas(
                matriculaRepository.count()
        );

        dashboard.setTotalDocentes(
                usuarioRepository
                        .countByRole_NombreRol(
                                "ROLE_DOCENTE"
                        )
        );

        dashboard.setTotalAlumnos(
                usuarioRepository
                        .countByRole_NombreRol(
                                "ROLE_ALUMNO"
                        )
        );

        return dashboard;
    }

    public List<Curso> obtenerCursosRecientes() {

    return cursoRepository
            .findTop5ByOrderByFechaCreacionDesc();
}
    public List<ActividadRecienteDTO> obtenerActividadesRecientes() {

        List<ActividadRecienteDTO> actividades =
                new ArrayList<>();

        agregarCursosRecientes(actividades);
        agregarMatriculasRecientes(actividades);
        agregarCertificadosRecientes(actividades);

        return actividades.stream()
                .filter(actividad ->
                        actividad.getFecha() != null
                )
                .sorted(
                        Comparator.comparing(
                                ActividadRecienteDTO::getFecha
                        ).reversed()
                )
                .limit(5)
                .toList();
    }

    private void agregarCursosRecientes(
            List<ActividadRecienteDTO> actividades) {

        List<Curso> cursos =
                cursoRepository
                        .findTop5ByOrderByFechaCreacionDesc();

        for (Curso curso : cursos) {

            String docente = "Sin docente";

            if (curso.getDocente() != null) {

                docente =
                        curso.getDocente().getNombres()
                        + " "
                        + curso.getDocente().getApellidos();
            }

            ActividadRecienteDTO actividad =
                    new ActividadRecienteDTO();

            actividad.setTitulo("Curso creado");

            actividad.setDescripcion(
                    docente
                    + " creó el curso "
                    + curso.getTitulo()
            );

            actividad.setFecha(
                    curso.getFechaCreacion()
            );

            actividad.setIcono(
                    "bi bi-journal-plus"
            );

            actividades.add(actividad);
        }
    }

    private void agregarMatriculasRecientes(
            List<ActividadRecienteDTO> actividades) {

        List<Matricula> matriculas =
                matriculaRepository
                        .findTop5ByOrderByFechaMatriculaDesc();

        for (Matricula matricula : matriculas) {

            String alumno = "Alumno";

            if (matricula.getAlumno() != null) {

                alumno =
                        matricula.getAlumno().getNombres()
                        + " "
                        + matricula.getAlumno().getApellidos();
            }

            String curso = "un curso";

            if (matricula.getCurso() != null) {

                curso =
                        matricula.getCurso().getTitulo();
            }

            ActividadRecienteDTO actividad =
                    new ActividadRecienteDTO();

            actividad.setTitulo("Nueva matrícula");

            actividad.setDescripcion(
                    alumno
                    + " se matriculó en "
                    + curso
            );

            actividad.setFecha(
                    matricula.getFechaMatricula()
            );

            actividad.setIcono(
                    "bi bi-person-check-fill"
            );

            actividades.add(actividad);
        }
    }

    private void agregarCertificadosRecientes(
            List<ActividadRecienteDTO> actividades) {

        List<Certificado> certificados =
                certificadoRepository
                        .findTop5ByOrderByFechaEmisionDesc();

        for (Certificado certificado : certificados) {

            String alumno = "Alumno";

            if (certificado.getAlumno() != null) {

                alumno =
                        certificado.getAlumno().getNombres()
                        + " "
                        + certificado.getAlumno().getApellidos();
            }

            String curso = "un curso";

            if (certificado.getCurso() != null) {

                curso =
                        certificado.getCurso().getTitulo();
            }

            ActividadRecienteDTO actividad =
                    new ActividadRecienteDTO();

            actividad.setTitulo(
                    "Certificado generado"
            );

            actividad.setDescripcion(
                    alumno
                    + " completó "
                    + curso
            );

            actividad.setFecha(
                    certificado.getFechaEmision()
            );

            actividad.setIcono(
                    "bi bi-award-fill"
            );

            actividades.add(actividad);
        }
    }
}
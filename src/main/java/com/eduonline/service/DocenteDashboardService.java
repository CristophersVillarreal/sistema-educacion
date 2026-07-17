package com.eduonline.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.entity.Curso;
import com.eduonline.repository.CursoRepository;
import com.eduonline.repository.MatriculaRepository;

@Service
public class DocenteDashboardService {

    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    public DocenteDashboardService(
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository) {

        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    public long totalCursos(String codigoDocente) {

        return cursoRepository
                .countByDocente_Codigo(codigoDocente);
    }

    public long cursosAprobados(String codigoDocente) {

        return cursoRepository
                .countByDocente_CodigoAndEstado(
                        codigoDocente,
                        "APROBADO"
                );
    }

    public long cursosPendientes(String codigoDocente) {

        return cursoRepository
                .countByDocente_CodigoAndEstado(
                        codigoDocente,
                        "PENDIENTE"
                );
    }

    public long totalMatriculas(String codigoDocente) {

        return matriculaRepository
                .contarMatriculasPorDocente(codigoDocente);
    }

    public List<Curso> cursosRecientes(String codigoDocente) {

        return cursoRepository
                .findTop5ByDocente_CodigoOrderByFechaCreacionDesc(
                        codigoDocente
                );
    }
}
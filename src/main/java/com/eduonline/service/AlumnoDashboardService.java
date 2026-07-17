package com.eduonline.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.entity.Matricula;
import com.eduonline.repository.CertificadoRepository;
import com.eduonline.repository.MatriculaRepository;

@Service
public class AlumnoDashboardService {

    private final MatriculaRepository matriculaRepository;
    private final CertificadoRepository certificadoRepository;

    public AlumnoDashboardService(
            MatriculaRepository matriculaRepository,
            CertificadoRepository certificadoRepository) {

        this.matriculaRepository = matriculaRepository;
        this.certificadoRepository = certificadoRepository;
    }

    public long totalCursos(String codigoAlumno) {

        return matriculaRepository
                .countByAlumno_Codigo(codigoAlumno);
    }

    public long cursosCompletados(String codigoAlumno) {

        return matriculaRepository
                .countByAlumno_CodigoAndCompletadoTrue(
                        codigoAlumno
                );
    }

    public long cursosEnProgreso(String codigoAlumno) {

        return matriculaRepository
                .countByAlumno_CodigoAndCompletadoFalse(
                        codigoAlumno
                );
    }

    public long totalCertificados(String codigoAlumno) {

        return certificadoRepository
                .countByAlumno_Codigo(codigoAlumno);
    }

    public List<Matricula> continuarAprendiendo(
            String codigoAlumno) {

        return matriculaRepository
                .findTop3ByAlumno_CodigoAndCompletadoFalseOrderByFechaMatriculaDesc(
                        codigoAlumno
                );
    }
}
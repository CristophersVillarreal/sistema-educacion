package com.eduonline.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.entity.Curso;
import com.eduonline.entity.Matricula;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.MatriculaRepository;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;

    public MatriculaService(
            MatriculaRepository matriculaRepository) {

        this.matriculaRepository = matriculaRepository;
    }

    public List<Matricula> listarPorAlumno(
            String codigoAlumno) {

        return matriculaRepository
                .findByAlumno_CodigoOrderByFechaMatriculaDesc(
                        codigoAlumno
                );
    }

    public boolean alumnoEstaMatriculado(
            String codigoAlumno,
            Integer idCurso) {

        return matriculaRepository
                .existsByAlumno_CodigoAndCurso_IdCurso(
                        codigoAlumno,
                        idCurso
                );
    }

    public Matricula matricularAlumno(
            Usuario alumno,
            Curso curso) {

        if (alumnoEstaMatriculado(
                alumno.getCodigo(),
                curso.getIdCurso())) {

            throw new IllegalArgumentException(
                    "El alumno ya está matriculado en este curso"
            );
        }

        Matricula matricula = new Matricula();

        matricula.setAlumno(alumno);
        matricula.setCurso(curso);
        matricula.setFechaMatricula(LocalDateTime.now());
        matricula.setPorcentajeAvance(0.00);
        matricula.setCompletado(false);

        return matriculaRepository.save(matricula);
    }

    public Matricula buscarMatricula(
            String codigoAlumno,
            Integer idCurso) {

        return matriculaRepository
                .findByAlumno_CodigoAndCurso_IdCurso(
                        codigoAlumno,
                        idCurso
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "El alumno no está matriculado en este curso"
                        ));
    }

    public Matricula completarCurso(
        String codigoAlumno,
        Integer idCurso) {

    Matricula matricula = buscarMatricula(
            codigoAlumno,
            idCurso
    );

    matricula.setPorcentajeAvance(100.0);
    matricula.setCompletado(true);

    return matriculaRepository.save(matricula);
}

        public List<Matricula> listarPorCurso(Integer idCurso) {

    return matriculaRepository
            .findByCurso_IdCursoOrderByAlumno_ApellidosAsc(idCurso);
}

public List<Matricula> listarTodas() {
    return matriculaRepository.findAll();
}
}
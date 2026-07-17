package com.eduonline.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Matricula;

@Repository
public interface MatriculaRepository
        extends JpaRepository<Matricula, Integer> {

    List<Matricula> findByAlumno_CodigoOrderByFechaMatriculaDesc(
            String codigoAlumno
    );

    Optional<Matricula> findByAlumno_CodigoAndCurso_IdCurso(
            String codigoAlumno,
            Integer idCurso
    );

    boolean existsByAlumno_CodigoAndCurso_IdCurso(
            String codigoAlumno,
            Integer idCurso
    );

    List<Matricula> findByCurso_IdCursoOrderByAlumno_ApellidosAsc(
        Integer idCurso
    );

    long countByCompletadoTrue();

    long countByCompletadoFalse();

    @Query("""
       SELECT COUNT(m)
       FROM Matricula m
       WHERE m.curso.docente.codigo = :codigoDocente
       """)
        long contarMatriculasPorDocente(
        @Param("codigoDocente") String codigoDocente
        );
    
    long countByAlumno_Codigo(String codigoAlumno);

long countByAlumno_CodigoAndCompletadoTrue(String codigoAlumno);

long countByAlumno_CodigoAndCompletadoFalse(String codigoAlumno);

List<Matricula> findTop3ByAlumno_CodigoAndCompletadoFalseOrderByFechaMatriculaDesc(
        String codigoAlumno
);        

List<Matricula> findTop5ByOrderByFechaMatriculaDesc();
}
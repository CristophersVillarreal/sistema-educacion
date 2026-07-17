package com.eduonline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Curso;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {

    List<Curso> findTop5ByOrderByFechaCreacionDesc();

    List<Curso> findAllByOrderByFechaCreacionDesc();

    List<Curso> findByDocente_CodigoOrderByFechaCreacionDesc(String codigoDocente);

    List<Curso> findByEstadoOrderByFechaCreacionDesc(String estado);

    long countByEstado(String estado);

    long countByDocente_Codigo(String codigoDocente);

    long countByDocente_CodigoAndEstado(
        String codigoDocente,
        String estado
    );

    List<Curso> findTop5ByDocente_CodigoOrderByFechaCreacionDesc(
        String codigoDocente
    );

}
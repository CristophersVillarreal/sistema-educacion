package com.eduonline.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Certificado;

@Repository
public interface CertificadoRepository
        extends JpaRepository<Certificado, Integer> {

    List<Certificado> findByAlumno_CodigoOrderByFechaEmisionDesc(
            String codigoAlumno
    );

    Optional<Certificado> findByAlumno_CodigoAndCurso_IdCurso(
            String codigoAlumno,
            Integer idCurso
    );

    boolean existsByAlumno_CodigoAndCurso_IdCurso(
            String codigoAlumno,
            Integer idCurso
    );

    Optional<Certificado> findByIdCertificadoAndAlumno_Codigo(
            Integer idCertificado,
            String codigoAlumno
    );

    long countByAlumno_Codigo(String codigoAlumno);

    List<Certificado> findTop5ByOrderByFechaEmisionDesc();
}
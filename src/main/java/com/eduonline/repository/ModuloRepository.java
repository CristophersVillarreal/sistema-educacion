package com.eduonline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Modulo;

@Repository
public interface ModuloRepository
        extends JpaRepository<Modulo, Integer> {

    List<Modulo> findByCurso_IdCursoOrderByOrdenAsc(
            Integer idCurso
    );
}
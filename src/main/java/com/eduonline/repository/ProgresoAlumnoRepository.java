package com.eduonline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.ProgresoAlumno;

@Repository
public interface ProgresoAlumnoRepository
        extends JpaRepository<ProgresoAlumno,Integer>{

}
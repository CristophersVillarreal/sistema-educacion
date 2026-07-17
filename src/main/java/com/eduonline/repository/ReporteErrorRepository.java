package com.eduonline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.ReporteError;

@Repository
public interface ReporteErrorRepository
        extends JpaRepository<ReporteError,Integer>{

}
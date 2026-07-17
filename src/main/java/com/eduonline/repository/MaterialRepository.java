package com.eduonline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Material;

@Repository
public interface MaterialRepository
        extends JpaRepository<Material, Integer> {

    List<Material> findByModulo_IdModuloOrderByFechaSubidaDesc(
            Integer idModulo
    );
}
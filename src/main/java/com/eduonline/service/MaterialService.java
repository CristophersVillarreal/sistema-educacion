package com.eduonline.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.entity.Material;
import com.eduonline.repository.MaterialRepository;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public List<Material> listarPorModulo(Integer idModulo) {

        return materialRepository
                .findByModulo_IdModuloOrderByFechaSubidaDesc(idModulo);
    }

    public Material buscarPorId(Integer idMaterial) {

        return materialRepository.findById(idMaterial)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Material no encontrado: " + idMaterial
                        ));
    }

    public Material guardar(Material material) {

        if (material.getFechaSubida() == null) {
            material.setFechaSubida(LocalDateTime.now());
        }

        return materialRepository.save(material);
    }
}
package com.eduonline.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eduonline.entity.Modulo;
import com.eduonline.repository.ModuloRepository;

@Service
public class ModuloService {

    private final ModuloRepository moduloRepository;

    public ModuloService(ModuloRepository moduloRepository) {
        this.moduloRepository = moduloRepository;
    }

    public List<Modulo> listarPorCurso(Integer idCurso) {

        return moduloRepository
                .findByCurso_IdCursoOrderByOrdenAsc(idCurso);
    }

    public Modulo buscarPorId(Integer idModulo) {

        return moduloRepository.findById(idModulo)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Módulo no encontrado: " + idModulo
                        ));
    }

    public Modulo guardar(Modulo modulo) {

        return moduloRepository.save(modulo);
    }
}
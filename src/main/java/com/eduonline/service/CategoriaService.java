package com.eduonline.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eduonline.entity.Categoria;
import com.eduonline.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> listarCategorias() {

        return categoriaRepository.findAllByOrderByNombreCategoriaAsc();
    }

    public Categoria guardarCategoria(Categoria categoria) {

        return categoriaRepository.save(categoria);
    }

    public Categoria buscarPorId(Integer idCategoria) {

        return categoriaRepository.findById(idCategoria)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Categoría no encontrada: " + idCategoria
                        ));
    }

}
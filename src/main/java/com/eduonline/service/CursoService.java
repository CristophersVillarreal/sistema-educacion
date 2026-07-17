package com.eduonline.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eduonline.entity.Curso;
import com.eduonline.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listarCursos() {
        return cursoRepository.findAllByOrderByFechaCreacionDesc();
    }

    public Curso guardarCurso(Curso curso) {

        if (curso.getFechaCreacion() == null) {
            curso.setFechaCreacion(LocalDateTime.now());
        }

        if (curso.getEstado() == null || curso.getEstado().isBlank()) {
            curso.setEstado("PENDIENTE");
        }

        return cursoRepository.save(curso);
    }

    public Curso buscarPorId(Integer idCurso) {
        return cursoRepository.findById(idCurso)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Curso no encontrado: " + idCurso
                        ));
    }

    public void cambiarEstado(Integer idCurso, String estado) {

    Curso curso = buscarPorId(idCurso);

    if (!estado.equals("APROBADO")
            && !estado.equals("RECHAZADO")
            && !estado.equals("PENDIENTE")) {

        throw new IllegalArgumentException("Estado de curso no válido");
    }

    curso.setEstado(estado);

    cursoRepository.save(curso);
}

    public List<Curso> listarCursosPorDocente(String codigoDocente) {

    return cursoRepository
            .findByDocente_CodigoOrderByFechaCreacionDesc(codigoDocente);
}

}
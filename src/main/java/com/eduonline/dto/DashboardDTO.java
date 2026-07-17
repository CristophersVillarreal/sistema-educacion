package com.eduonline.dto;

import java.util.List;

import com.eduonline.entity.Curso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardDTO {

    private Long totalCursos;

    private Long totalDocentes;

    private Long totalAlumnos;

    private Long totalMatriculas;

    private List<Curso> cursosRecientes;

}
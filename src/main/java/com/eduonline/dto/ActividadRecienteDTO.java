package com.eduonline.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActividadRecienteDTO {

    private String titulo;

    private String descripcion;

    private LocalDateTime fecha;

    private String icono;
}
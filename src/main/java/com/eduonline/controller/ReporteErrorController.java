package com.eduonline.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReporteErrorController {

    private static final Path ARCHIVO_REPORTES =
            Path.of("reportes-errores.txt");

    @GetMapping("/docente/reportar-error")
    public String mostrarFormulario(Model model) {

        model.addAttribute(
                "paginaActiva",
                "reportarError"
        );

        return "docente/reportar-error";
    }

    @PostMapping("/docente/reportar-error")
    public String guardarReporte(
            Authentication authentication,
            @RequestParam String asunto,
            @RequestParam String descripcion) {

        String fecha = LocalDateTime.now()
                .format(
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy HH:mm:ss"
                        )
                );

        String reporte =
                "------------------------------------------\n"
                + "Fecha: " + fecha + "\n"
                + "Docente: "
                + authentication.getName() + "\n"
                + "Asunto: " + limpiar(asunto) + "\n"
                + "Descripción: "
                + limpiar(descripcion) + "\n";

        try {

            Files.writeString(
                    ARCHIVO_REPORTES,
                    reporte,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException e) {

            return "redirect:/docente/reportar-error?error";
        }

        return "redirect:/docente/reportar-error?enviado";
    }

    private String limpiar(String texto) {

        if (texto == null) {
            return "";
        }

        return texto
                .replace("\r", " ")
                .replace("\n", " ")
                .trim();
    }
}
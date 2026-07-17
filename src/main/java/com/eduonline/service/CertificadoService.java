package com.eduonline.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.stereotype.Service;

import com.eduonline.entity.Certificado;
import com.eduonline.entity.Curso;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.CertificadoRepository;

@Service
public class CertificadoService {

    private final CertificadoRepository certificadoRepository;

    public CertificadoService(
            CertificadoRepository certificadoRepository) {

        this.certificadoRepository = certificadoRepository;
    }

    public List<Certificado> listarPorAlumno(
            String codigoAlumno) {

        return certificadoRepository
                .findByAlumno_CodigoOrderByFechaEmisionDesc(
                        codigoAlumno
                );
    }

    public Certificado buscarCertificadoDelAlumno(
            Integer idCertificado,
            String codigoAlumno) {

        return certificadoRepository
                .findByIdCertificadoAndAlumno_Codigo(
                        idCertificado,
                        codigoAlumno
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Certificado no encontrado"
                        ));
    }

    public Certificado generarCertificado(
            Usuario alumno,
            Curso curso) {

        return certificadoRepository
                .findByAlumno_CodigoAndCurso_IdCurso(
                        alumno.getCodigo(),
                        curso.getIdCurso()
                )
                .orElseGet(() -> {

                    Certificado certificado = new Certificado();

                    certificado.setAlumno(alumno);
                    certificado.setCurso(curso);
                    certificado.setFechaEmision(LocalDateTime.now());

                    certificado.setCodigoVerificacion(
                            UUID.randomUUID()
                                    .toString()
                                    .replace("-", "")
                                    .substring(0, 10)
                                    .toUpperCase()
                    );

                    certificado.setCertificadoUrl("/alumno/certificados/pdf");

                    return certificadoRepository.save(certificado);
                });
    }

    public byte[] generarPdf(Certificado certificado)
            throws IOException {

        try (PDDocument documento = new PDDocument();
             ByteArrayOutputStream salida =
                     new ByteArrayOutputStream()) {

            /*
             * Página A4 horizontal.
             */
            PDRectangle paginaHorizontal = new PDRectangle(
                    PDRectangle.A4.getHeight(),
                    PDRectangle.A4.getWidth()
            );

            PDPage pagina = new PDPage(paginaHorizontal);

            documento.addPage(pagina);

            PDFont fuenteNormal = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA
            );

            PDFont fuenteNegrita = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            PDFont fuenteCursiva = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA_OBLIQUE
            );

            try (PDPageContentStream contenido =
                         new PDPageContentStream(
                                 documento,
                                 pagina
                         )) {

                float ancho = paginaHorizontal.getWidth();
                float alto = paginaHorizontal.getHeight();

                /*
                 * Fondo.
                 */
                contenido.setNonStrokingColor(
                246f / 255f,
                250f / 255f,
                253f / 255f
                );
                contenido.addRect(
                        0,
                        0,
                        ancho,
                        alto
                );

                contenido.fill();

                /*
                 * Marco exterior azul.
                 */
                contenido.setStrokingColor(
                        13f / 255f,
                        59f / 255f,
                        102f / 255f
                );

                contenido.setLineWidth(7);

                contenido.addRect(
                        25,
                        25,
                        ancho - 50,
                        alto - 50
                );

                contenido.stroke();

                /*
                 * Marco interior celeste.
                 */
                contenido.setStrokingColor(
                        47f / 255f,
                        167f / 255f,
                        215f / 255f
                );

                contenido.setLineWidth(2);

                contenido.addRect(
                        38,
                        38,
                        ancho - 76,
                        alto - 76
                );

                contenido.stroke();

                /*
                 * Título de la plataforma.
                 */
                escribirCentrado(
                        contenido,
                        fuenteNegrita,
                        30,
                        "EDUONLINE",
                        ancho,
                        alto - 100,
                        13,
                        59,
                        102
                );

                escribirCentrado(
                        contenido,
                        fuenteNormal,
                        15,
                        "Plataforma Educativa",
                        ancho,
                        alto - 128,
                        47,
                        167,
                        215
                );

                /*
                 * Título principal.
                 */
                escribirCentrado(
                        contenido,
                        fuenteNegrita,
                        27,
                        "CERTIFICADO DE FINALIZACION",
                        ancho,
                        alto - 195,
                        13,
                        59,
                        102
                );

                escribirCentrado(
                        contenido,
                        fuenteNormal,
                        16,
                        "Se certifica que",
                        ancho,
                        alto - 240,
                        70,
                        85,
                        105
                );

                String nombreAlumno =
                        certificado.getAlumno().getNombres()
                        + " "
                        + certificado.getAlumno().getApellidos();

                escribirCentrado(
                        contenido,
                        fuenteNegrita,
                        26,
                        nombreAlumno,
                        ancho,
                        alto - 285,
                        20,
                        75,
                        125
                );

                escribirCentrado(
                        contenido,
                        fuenteNormal,
                        16,
                        "ha completado satisfactoriamente el curso",
                        ancho,
                        alto - 330,
                        70,
                        85,
                        105
                );

                String nombreCurso =
                        certificado.getCurso().getTitulo();

                escribirCentrado(
                        contenido,
                        fuenteNegrita,
                        23,
                        nombreCurso,
                        ancho,
                        alto - 375,
                        47,
                        130,
                        180
                );

                String docente = "Docente responsable: ";

                if (certificado.getCurso().getDocente() != null) {

                    docente +=
                            certificado.getCurso()
                                    .getDocente()
                                    .getNombres()
                            + " "
                            + certificado.getCurso()
                                    .getDocente()
                                    .getApellidos();

                } else {

                    docente += "No registrado";
                }

                escribirCentrado(
                        contenido,
                        fuenteCursiva,
                        13,
                        docente,
                        ancho,
                        alto - 415,
                        70,
                        85,
                        105
                );

                DateTimeFormatter formato =
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy"
                        );

                String fecha = certificado.getFechaEmision()
                        .format(formato);

                escribirCentrado(
                        contenido,
                        fuenteNormal,
                        13,
                        "Fecha de emision: " + fecha,
                        ancho,
                        125,
                        70,
                        85,
                        105
                );

                escribirCentrado(
                        contenido,
                        fuenteNegrita,
                        12,
                        "Codigo de verificacion: "
                                + certificado
                                .getCodigoVerificacion(),
                        ancho,
                        95,
                        13,
                        59,
                        102
                );

                escribirCentrado(
                        contenido,
                        fuenteNormal,
                        10,
                        "Este certificado acredita la finalizacion del curso en EduOnline.",
                        ancho,
                        68,
                        100,
                        110,
                        125
                );
            }

            documento.save(salida);

            return salida.toByteArray();
        }
    }

   private void escribirCentrado(
        PDPageContentStream contenido,
        PDFont fuente,
        float tamanio,
        String texto,
        float anchoPagina,
        float posicionY,
        int rojo,
        int verde,
        int azul)
        throws IOException {

    if (texto == null) {
        texto = "";
    }

    if (texto.length() > 75) {
        texto = texto.substring(0, 72) + "...";
    }

    float anchoTexto =
            fuente.getStringWidth(texto)
            / 1000
            * tamanio;

    float posicionX =
            (anchoPagina - anchoTexto) / 2;

    contenido.beginText();

    contenido.setFont(
            fuente,
            tamanio
    );

    contenido.setNonStrokingColor(
            rojo / 255f,
            verde / 255f,
            azul / 255f
    );

    contenido.newLineAtOffset(
            posicionX,
            posicionY
    );

    contenido.showText(texto);

    contenido.endText();
}
}
package edu.utvt.evaluacion_1_jfa_dwp.dto;

import java.time.LocalDate;
import java.util.List;

public record EvaluacionResponseDTO(

        Long id,
        Long docenteId,
        Long estudianteId,
        Long cuestionarioId,
        LocalDate fecha,
        Integer puntajeTotal,
        List<RespuestaDTO> respuestas,
        String comentario

) {}
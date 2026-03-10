package edu.utvt.evaluacion_1_jfa_dwp.dto;

import java.util.List;

public record EvaluacionDTO(
        Long estudianteId,
        Long docenteId,
        Long cuestionarioId,
        List<RespuestaDTO> respuestas,
        String comentario
) {}
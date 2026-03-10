package edu.utvt.evaluacion_1_jfa_dwp.mapper;

import edu.utvt.evaluacion_1_jfa_dwp.dto.*;
import edu.utvt.evaluacion_1_jfa_dwp.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EvaluacionMapper {

    @Mapping(source = "docenteId", target = "docente", qualifiedByName = "idToDocente")
    @Mapping(source = "estudianteId", target = "estudiante", qualifiedByName = "idToEstudiante")
    @Mapping(source = "cuestionarioId", target = "cuestionario", qualifiedByName = "idToCuestionario")
    @Mapping(target = "respuestas", ignore = true) // Las respuestas se manejan manualmente en el Service
    Evaluacion toEntity(EvaluacionDTO dto);

    @Mapping(source = "docente.id", target = "docenteId")
    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(source = "cuestionario.id", target = "cuestionarioId")
    @Mapping(source = "respuestas", target = "respuestas")
    EvaluacionResponseDTO toResponseDTO(Evaluacion evaluacion);


    @Named("idToDocente")
    default Docente mapDocente(Long id) {
        if (id == null) return null;
        Docente docente = new Docente();
        docente.setId(id);
        return docente;
    }

    @Named("idToEstudiante")
    default Estudiante mapEstudiante(Long id) {
        if (id == null) return null;
        Estudiante estudiante = new Estudiante();
        estudiante.setId(id);
        return estudiante;
    }

    @Named("idToCuestionario")
    default Cuestionario mapCuestionario(Long id) {
        if (id == null) return null;
        Cuestionario cuestionario = new Cuestionario();
        cuestionario.setId(id);
        return cuestionario;
    }
    default List<Integer> mapRespuestas(List<RespuestaEva> respuestas) {
        if (respuestas == null) return null;
        return respuestas.stream()
                .map(RespuestaEva::getPuntaje)
                .toList();
    }
}
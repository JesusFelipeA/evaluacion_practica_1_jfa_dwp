package edu.utvt.evaluacion_1_jfa_dwp.services;

import edu.utvt.evaluacion_1_jfa_dwp.common.NotFoundElementException;
import edu.utvt.evaluacion_1_jfa_dwp.dto.EvaluacionDTO;
import edu.utvt.evaluacion_1_jfa_dwp.dto.EvaluacionResponseDTO;
import edu.utvt.evaluacion_1_jfa_dwp.entities.Evaluacion;
import edu.utvt.evaluacion_1_jfa_dwp.entities.Pregunta;
import edu.utvt.evaluacion_1_jfa_dwp.entities.RespuestaEva;
import edu.utvt.evaluacion_1_jfa_dwp.mapper.EvaluacionMapper;
import edu.utvt.evaluacion_1_jfa_dwp.repositories.EvaluacionRepository;
import edu.utvt.evaluacion_1_jfa_dwp.repositories.PreguntaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluacionService {

    private final EvaluacionRepository repository;
    private final PreguntaRepository preguntaRepository;
    private final EvaluacionMapper mapper;

    public EvaluacionResponseDTO save(EvaluacionDTO dto) {
        Evaluacion evaluacion = mapper.toEntity(dto);
        evaluacion.setFecha(LocalDate.now());

        List<RespuestaEva> respuestas = dto.respuestas().stream().map(r -> {
            Pregunta pregunta = preguntaRepository.findById(r.preguntaId())
                    .orElseThrow(() -> new NotFoundElementException("Pregunta no encontrada"));

            RespuestaEva respuesta = new RespuestaEva();
            respuesta.setPregunta(pregunta);
            respuesta.setEvaluacion(evaluacion);
            respuesta.setPuntaje(r.puntaje());
            return respuesta;
        }).toList();

        evaluacion.setRespuestas(respuestas);
        evaluacion.setPuntajeTotal(respuestas.stream().mapToInt(RespuestaEva::getPuntaje).sum());

        return mapper.toResponseDTO(repository.save(evaluacion));
    }

    public List<EvaluacionResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    public EvaluacionResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponseDTO)
                .orElseThrow(() -> new NotFoundElementException("Evaluación no encontrada"));
    }

    public EvaluacionResponseDTO update(EvaluacionDTO dto, Long id) {
        Evaluacion evaluacion = repository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Evaluación no encontrada"));

        Evaluacion nueva = mapper.toEntity(dto);
        evaluacion.setDocente(nueva.getDocente());
        evaluacion.setEstudiante(nueva.getEstudiante());
        evaluacion.setCuestionario(nueva.getCuestionario());

        List<RespuestaEva> respuestas = dto.respuestas().stream().map(r -> {
            Pregunta pregunta = preguntaRepository.findById(r.preguntaId())
                    .orElseThrow(() -> new NotFoundElementException("Pregunta no encontrada"));
            RespuestaEva respuesta = new RespuestaEva();
            respuesta.setPregunta(pregunta);
            respuesta.setEvaluacion(evaluacion);
            respuesta.setPuntaje(r.puntaje());
            return respuesta;
        }).toList();

        evaluacion.setRespuestas(respuestas);
        evaluacion.setPuntajeTotal(respuestas.stream().mapToInt(RespuestaEva::getPuntaje).sum());

        return mapper.toResponseDTO(repository.save(evaluacion));
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundElementException("Evaluación no encontrada");
        }
        repository.deleteById(id);
    }
}
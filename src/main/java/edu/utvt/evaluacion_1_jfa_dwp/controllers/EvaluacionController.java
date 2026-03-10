package edu.utvt.evaluacion_1_jfa_dwp.controllers;

import edu.utvt.evaluacion_1_jfa_dwp.dto.EvaluacionDTO;
import edu.utvt.evaluacion_1_jfa_dwp.dto.EvaluacionResponseDTO;
import edu.utvt.evaluacion_1_jfa_dwp.services.EvaluacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/evaluaciones")
@RequiredArgsConstructor
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    @GetMapping
    public ResponseEntity<List<EvaluacionResponseDTO>> getAllEvaluaciones(){

        return ResponseEntity.ok(evaluacionService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvaluacionResponseDTO> getEvaluacionById(
            @PathVariable Long id){

        return ResponseEntity.ok(evaluacionService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EvaluacionResponseDTO> createEvaluacion(
            @Valid @RequestBody EvaluacionDTO dto){

        return new ResponseEntity<>(
                evaluacionService.save(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvaluacionResponseDTO> updateEvaluacion(
            @PathVariable Long id,
            @Valid @RequestBody EvaluacionDTO dto){

        return ResponseEntity.ok(
                evaluacionService.update(dto, id)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvaluacion(
            @PathVariable Long id){

        evaluacionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
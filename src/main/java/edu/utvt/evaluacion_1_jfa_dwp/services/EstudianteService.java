package edu.utvt.evaluacion_1_jfa_dwp.services;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Estudiante;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface EstudianteService {
    public Estudiante save(Estudiante estudiante);

    public Estudiante update(Estudiante estudiante, Long estudianteId);

    public Optional<Estudiante> findById(Long estudianteId);

    public List<Estudiante> findAll();

    public void deleteById(Long estudianteId);

    public Page<Estudiante> findAll(Integer page, Integer pageSize);
}
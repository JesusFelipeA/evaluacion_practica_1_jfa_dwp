package edu.utvt.evaluacion_1_jfa_dwp.repositories;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}
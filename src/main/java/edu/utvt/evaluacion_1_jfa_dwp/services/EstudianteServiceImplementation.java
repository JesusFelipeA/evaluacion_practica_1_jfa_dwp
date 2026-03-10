package edu.utvt.evaluacion_1_jfa_dwp.services;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Estudiante;
import edu.utvt.evaluacion_1_jfa_dwp.repositories.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServiceImplementation implements EstudianteService{

    @Autowired
    EstudianteRepository estudianteRepository;

    @Override
    public Estudiante save(Estudiante estudiante) {
        return this.estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante update(Estudiante estudiante, Long estudianteId) {
        Optional<Estudiante> estudianteOptional = this.estudianteRepository.findById(estudianteId);
        if (estudianteOptional.isPresent()) {
            Estudiante newEstudiante = estudianteOptional.get();
            newEstudiante.setNombre(estudiante.getNombre());
            newEstudiante.setMatricula(estudiante.getMatricula());
            return this.estudianteRepository.save(newEstudiante);
        }
        return estudianteOptional.orElseThrow();
    }

    @Override
    public Optional<Estudiante> findById(Long estudianteId) {
        return this.estudianteRepository.findById(estudianteId);
    }

    @Override
    public List<Estudiante> findAll() {
        return this.estudianteRepository.findAll();
    }

    @Override
    public void deleteById(Long estudianteId) {
        Estudiante estudianteOptional = this.estudianteRepository.findById(estudianteId).orElseThrow(() -> new RuntimeException("No existe el estudiante"));
        this.estudianteRepository.delete(estudianteOptional);
    }

    @Override
    public Page<Estudiante> findAll(Integer page, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, "nombre"));
        return this.estudianteRepository.findAll(pageRequest);
    }
}

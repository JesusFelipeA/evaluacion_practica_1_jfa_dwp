package edu.utvt.evaluacion_1_jfa_dwp.services;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Docente;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface DocenteService {
    public Docente save(Docente docente);

    public Docente update(Docente docente, Long docenteId);

    public Optional<Docente> findById(Long docenteId);

    public List<Docente> findAll();

    public void deleteById(Long docenteId);

    public Page<Docente> findAll(Integer page, Integer pageSize);
}
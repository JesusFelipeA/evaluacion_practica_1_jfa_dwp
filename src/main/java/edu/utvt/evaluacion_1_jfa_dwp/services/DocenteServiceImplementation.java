package edu.utvt.evaluacion_1_jfa_dwp.services;


import edu.utvt.evaluacion_1_jfa_dwp.common.NotFoundElementException;
import edu.utvt.evaluacion_1_jfa_dwp.entities.Docente;
import edu.utvt.evaluacion_1_jfa_dwp.repositories.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocenteServiceImplementation implements DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    @Override
    public Docente save(Docente docente) {
        return this.docenteRepository.save(docente);
    }

    @Override
    public Docente update(Docente docente, Long docenteId) {
        Optional<Docente> docenteOptional = this.docenteRepository.findById(docenteId);
        if (docenteOptional.isPresent()) {
            Docente newDocente = docenteOptional.get();
            newDocente.setNombre(docente.getNombre());
            newDocente.setCorreo(docente.getCorreo());
            return this.docenteRepository.save(newDocente);
        }
        return docenteOptional.orElseThrow();
    }

    @Override
    public Optional<Docente> findById(Long docenteId) {
        return this.docenteRepository.findById(docenteId);
    }

    @Override
    public List<Docente> findAll() {
        return this.docenteRepository.findAll();
    }

    @Override
    public void deleteById(Long docenteId) {
        Docente docenteOptional = this.docenteRepository.findById(docenteId).orElseThrow(() -> new NotFoundElementException("No existe el docente"));
        this.docenteRepository.delete(docenteOptional);
    }

    @Override
    public Page<Docente> findAll(Integer page, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, "nombre"));
        return this.docenteRepository.findAll(pageRequest);
    }
}

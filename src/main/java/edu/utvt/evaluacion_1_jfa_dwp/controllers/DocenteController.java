package edu.utvt.evaluacion_1_jfa_dwp.controllers;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Docente;
import edu.utvt.evaluacion_1_jfa_dwp.services.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/v1/docentes")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @GetMapping("/all")
    public List<Docente> getAllDocentes(){
        return docenteService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> getDocenteById(@PathVariable Long id){
        return ResponseEntity.of(this.docenteService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocenteById(@PathVariable Long id){
        this.docenteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Docente> createDocente(@RequestBody Docente docente){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.docenteService.save(docente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> updateDocente(@RequestBody Docente docente, @PathVariable Long id){
        return ResponseEntity.ok(this.docenteService.update(docente,id));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Docente>> findAllDocentes(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "50") Integer size){
        return ResponseEntity.ok(this.docenteService.findAll(page, size));
    }
}
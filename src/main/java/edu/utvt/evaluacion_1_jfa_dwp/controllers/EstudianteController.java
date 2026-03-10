package edu.utvt.evaluacion_1_jfa_dwp.controllers;

import edu.utvt.evaluacion_1_jfa_dwp.entities.Estudiante;
import edu.utvt.evaluacion_1_jfa_dwp.services.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/all")
    public List<Estudiante> getAllEstudiantes(){
        return estudianteService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> getEstudianteById(@PathVariable Long id){
        return ResponseEntity.of(this.estudianteService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstudianteById(@PathVariable Long id){
        this.estudianteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Estudiante> createEstudiante(@RequestBody Estudiante estudiante){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.estudianteService.save(estudiante));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> updateEstudiante(@RequestBody Estudiante estudiante, @PathVariable Long id){
        return ResponseEntity.ok(this.estudianteService.update(estudiante,id));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Estudiante>> findAllEstudiantes(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "50") Integer size){
        return ResponseEntity.ok(this.estudianteService.findAll(page, size));
    }
}
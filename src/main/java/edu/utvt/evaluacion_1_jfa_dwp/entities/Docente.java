package edu.utvt.evaluacion_1_jfa_dwp.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity(name = "tb_docentes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@DiscriminatorValue("2")
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 100)
    private String correo;

}

package edu.utvt.evaluacion_1_jfa_dwp.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "tb_preguntas")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuestionario_id", nullable = false)
    private Cuestionario cuestionario;
    @Column(nullable = false)
    private String texto;

    @Column(nullable = false)
    private Integer puntajeMaximo;

}
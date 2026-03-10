package edu.utvt.evaluacion_1_jfa_dwp.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "tb_respuestas_eva")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaEva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id", nullable = false)
    private Evaluacion evaluacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pregunta_id", nullable = false)
    private Pregunta pregunta;

    @Column(nullable = false)
    private Integer puntaje;
}
package com.springdata.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="evaluacion_id")
    private Evaluacion evaluacion;

    @ManyToOne
    @JoinColumn(name="pregunta_id")
    private Pregunta pregunta;

    private Integer valor;

}
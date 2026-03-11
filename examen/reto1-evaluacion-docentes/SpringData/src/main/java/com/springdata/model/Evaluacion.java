package com.springdata.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="estudiante_id")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name="docente_id")
    private Docente docente;

    private Double puntajeFinal;

    private String comentario;

}
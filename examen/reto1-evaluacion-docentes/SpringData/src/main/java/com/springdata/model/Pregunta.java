package com.springdata.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;

    @ManyToOne
    @JoinColumn(name="cuestionario_id")
    private Cuestionario cuestionario;

}
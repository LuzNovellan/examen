package com.springdata.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String correo;

    private String departamento;

}
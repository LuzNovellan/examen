package com.springdata.controller;

import com.springdata.model.Evaluacion;
import com.springdata.repository.EvaluacionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionController(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    @GetMapping
    public List<Evaluacion> listar(){
        return evaluacionRepository.findAll();
    }

    @PostMapping
    public Evaluacion crear(@RequestBody Evaluacion evaluacion){
        return evaluacionRepository.save(evaluacion);
    }

    @PutMapping("/{id}")
    public Evaluacion actualizar(@PathVariable Long id, @RequestBody Evaluacion evaluacion){
        evaluacion.setId(id);
        return evaluacionRepository.save(evaluacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        evaluacionRepository.deleteById(id);
    }
}
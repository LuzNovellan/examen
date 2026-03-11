package com.springdata.controller;

import com.springdata.model.Pregunta;
import com.springdata.repository.PreguntaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/preguntas")
public class PreguntaController {

    private final PreguntaRepository preguntaRepository;

    public PreguntaController(PreguntaRepository preguntaRepository) {
        this.preguntaRepository = preguntaRepository;
    }

    @GetMapping
    public List<Pregunta> listar(){
        return preguntaRepository.findAll();
    }

    @PostMapping
    public Pregunta crear(@RequestBody Pregunta pregunta){
        return preguntaRepository.save(pregunta);
    }

    @PutMapping("/{id}")
    public Pregunta actualizar(@PathVariable Long id, @RequestBody Pregunta pregunta){
        pregunta.setId(id);
        return preguntaRepository.save(pregunta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        preguntaRepository.deleteById(id);
    }
}
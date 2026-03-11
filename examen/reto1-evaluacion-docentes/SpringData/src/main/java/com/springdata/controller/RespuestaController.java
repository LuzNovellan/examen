package com.springdata.controller;

import com.springdata.model.Respuesta;
import com.springdata.repository.RespuestaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    private final RespuestaRepository respuestaRepository;

    public RespuestaController(RespuestaRepository respuestaRepository) {
        this.respuestaRepository = respuestaRepository;
    }

    @GetMapping
    public List<Respuesta> listar(){
        return respuestaRepository.findAll();
    }

    @PostMapping
    public Respuesta crear(@RequestBody Respuesta respuesta){
        return respuestaRepository.save(respuesta);
    }

    @PutMapping("/{id}")
    public Respuesta actualizar(@PathVariable Long id, @RequestBody Respuesta respuesta){
        respuesta.setId(id);
        return respuestaRepository.save(respuesta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        respuestaRepository.deleteById(id);
    }
}

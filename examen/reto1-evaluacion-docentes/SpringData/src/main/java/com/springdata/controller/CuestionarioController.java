package com.springdata.controller;

import com.springdata.model.Cuestionario;
import com.springdata.repository.CuestionarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuestionarios")
public class CuestionarioController {

    private final CuestionarioRepository cuestionarioRepository;

    public CuestionarioController(CuestionarioRepository cuestionarioRepository) {
        this.cuestionarioRepository = cuestionarioRepository;
    }

    @GetMapping
    public List<Cuestionario> listar(){
        return cuestionarioRepository.findAll();
    }

    @PostMapping
    public Cuestionario crear(@RequestBody Cuestionario cuestionario){
        return cuestionarioRepository.save(cuestionario);
    }

    @PutMapping("/{id}")
    public Cuestionario actualizar(@PathVariable Long id, @RequestBody Cuestionario cuestionario){
        cuestionario.setId(id);
        return cuestionarioRepository.save(cuestionario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        cuestionarioRepository.deleteById(id);
    }
}
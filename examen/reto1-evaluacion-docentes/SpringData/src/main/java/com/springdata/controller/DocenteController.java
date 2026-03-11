package com.springdata.controller;

import com.springdata.model.Docente;
import com.springdata.repository.DocenteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docentes")
public class DocenteController {

    private final DocenteRepository docenteRepository;

    public DocenteController(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    @GetMapping
    public List<Docente> listar(){
        return docenteRepository.findAll();
    }

    @PostMapping
    public Docente crear(@RequestBody Docente docente){
        return docenteRepository.save(docente);
    }

    @PutMapping("/{id}")
    public Docente actualizar(@PathVariable Long id, @RequestBody Docente docente){
        docente.setId(id);
        return docenteRepository.save(docente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        docenteRepository.deleteById(id);
    }
}
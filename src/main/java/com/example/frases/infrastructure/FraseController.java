package com.example.frases.infrastructure;

import com.example.frases.application.FraseService;
import com.example.frases.domain.entities.Frase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/frase")

public class FraseController {
    @Autowired
    private FraseService servicio;

    @GetMapping("/frase")
    public List<Frase> findAll() {
        return servicio.findAll();
    }

    @GetMapping("/frase/{id}")
    public Frase findById(@PathVariable Long id) {
        return servicio.findById(id);
    }

    @PostMapping("/frase")
    @ResponseStatus(HttpStatus.CREATED)
    public Frase save(@RequestBody Frase frase) {
        return servicio.save(frase);
    }

    @PutMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Frase update(@PathVariable Long id, @RequestBody Frase frase) {
        Frase f = servicio.findById(id);
        f.setTexto(frase.getTexto());
        f.setAutor(frase.getAutor());
        return servicio.save(f);
    }

    @DeleteMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        servicio.deleteById(id);
    }
}

//http://localhost:8084/api/v1/frases/frase
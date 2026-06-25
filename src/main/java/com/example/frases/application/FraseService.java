package com.example.frases.application;

import com.example.frases.domain.entities.Frase;

import java.util.List;

public interface FraseService {
    public List<Frase> findAll();
    public  Frase findById(Long id);
    public Frase save(Frase frase);
    public void deleteById(Long id);
}

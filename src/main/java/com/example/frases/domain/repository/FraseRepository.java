package com.example.frases.domain.repository;

import com.example.frases.domain.entities.Frase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraseRepository extends JpaRepository<Frase, Long> {

}

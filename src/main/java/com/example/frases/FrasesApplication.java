package com.example.frases;

import com.example.frases.domain.entities.Frase;
import com.example.frases.domain.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FrasesApplication implements CommandLineRunner {



    @Override
    public void run(String... args) throws Exception {
        //Frase f = new Frase();
        //f.setId(1L);
        //f.setAutor("Tú");
        //f.setTexto("Adiós");

        //dao.save(f); //Crea o actualiza
        //IO.println(dao.findById());
        //IO.println(dao.findAll());

        //dao.deleteById(f.getId());

//        Frase f2 = Frase.builder()
//                .id(2L)
//                .texto("Ya me quiero ir")
//                .autor("Yo")
//                .build();

    }

    public static void main(String[] args) {
        SpringApplication.run(FrasesApplication.class, args);
    }

}

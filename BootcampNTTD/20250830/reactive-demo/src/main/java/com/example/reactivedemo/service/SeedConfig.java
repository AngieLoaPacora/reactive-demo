package com.example.reactivedemo.service;

import com.example.reactivedemo.model.Numero;
import com.example.reactivedemo.repository.NumeroRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;;
import reactor.core.publisher.Flux;

public class SeedConfig {
@Bean
    CommandLineRunner seed(NumeroRepository repository){
    return args -> repository.deleteAll()
            .thenMany(Flux.just(1,2,3,4,5,6,7,8,9,10).map(Numero::new))
            .flatMap(repository::save)
            .then()
            .subscribe();
}

}

package com.example.reactivedemo.repository;

import com.example.reactivedemo.model.Numero;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.Tailable;

@Repository
public interface NumeroRepository extends ReactiveMongoRepository<Numero, String> {
Flux<Numero> findByValorGreaterThan(int min);

@Tailable
    Flux<Numero>findBy();   //streaming continuo
}

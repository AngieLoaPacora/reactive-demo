package com.example.reactivedemo.service;

import com.example.reactivedemo.model.Numero;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class NumeroService {

    private final ReactiveMongoTemplate mongoTemplate;

    public NumeroService(ReactiveMongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public Mono<Numero> create(Numero numero) {
        return mongoTemplate.save(numero);
    }

    public Flux<Numero> listar() {
        return mongoTemplate.findAll(Numero.class);
    }

    public Flux<Numero> paresStream() {
        return mongoTemplate
                .tail(new org.springframework.data.mongodb.core.query.Query(), Numero.class)
                .filter(n -> n.getValor() % 2 == 0);
    }
}
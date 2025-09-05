package com.example.reactivedemo.controller;

import com.example.reactivedemo.model.Numero;
import com.example.reactivedemo.service.NumeroService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/mu,eros")
public class NumeroController {
    private final NumeroService service;

    public NumeroController(NumeroService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Numero> create(@RequestBody Numero numero) {
        return service.create(numero);
    }
@GetMapping
    public Flux<Numero> listar(){
        return service.listar();
}
//Server -Sent Events (stream en tiempo real)
    @GetMapping(value = "/pares", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Numero> streamPares(){
        return service.paresStream();
    }
}

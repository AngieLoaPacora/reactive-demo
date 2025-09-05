package com.example.reactivedemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.CollectionOptions;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import reactor.core.publisher.Mono;

@Configuration
public class MongoConfig {

    @Bean
    public CommandLineRunner initCappedCollection(ReactiveMongoTemplate mongoTemplate) {
        return args -> mongoTemplate.collectionExists("numeros")
                .flatMap(exists -> {
                    if (!exists) {
                        return mongoTemplate.createCollection("numeros",
                                CollectionOptions.empty().capped().size(102400));
                    }
                    return Mono.empty();
                })
                .subscribe();
    }
}
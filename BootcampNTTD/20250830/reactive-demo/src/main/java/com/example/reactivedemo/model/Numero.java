package com.example.reactivedemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "numeros")
@Data
@AllArgsConstructor

public class Numero {
@Id
private String id;
    private Integer valor;

    public Numero() {
    }

    public Numero(Integer valor) {
        this.valor = valor;}

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}
    public Integer getValor() {return valor;}
    public void setValor(Integer valor) {this.valor = valor;}
    }


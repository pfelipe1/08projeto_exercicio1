package com.example.a08projeto_exercicio1.model;

public class Ingresso {
    private String codigo;
    private float valor;

    public Ingresso(String codigo, float valor) {
        this.codigo = codigo;
        this.valor = valor;
    }

    public String getCodigo() {
        return codigo;
    }

    public float getValor() {
        return valor;
    }

    public float valorFinal(float taxaConveniencia) {
        return valor + taxaConveniencia;
    }
}
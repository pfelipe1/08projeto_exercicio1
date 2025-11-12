package com.example.a08projeto_exercicio1.model;

public class IngressoVIP extends Ingresso {
    private String funcao;

    public IngressoVIP(String codigo, float valor, String funcao) {
        super(codigo, valor);
        this.funcao = funcao;
    }

    public String getFuncao() {
        return funcao;
    }

    public float valorFinal(float taxaConveniencia) {
        float base = super.valorFinal(taxaConveniencia);
        return base * 1.18f;
    }
}
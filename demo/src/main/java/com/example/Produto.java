package com.example;

public abstract class Produto {
    protected Imposto imposto; 
    protected String nome;
    protected double precoBase;

    protected Produto(String nome, double precoBase, Imposto imposto) {
        this.nome = nome;
        this.precoBase = precoBase;
        this.imposto = imposto;
    }
    public abstract String exibirDetalhes();
}

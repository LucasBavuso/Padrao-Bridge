package com.example;

public class Alimento extends Produto {
    public Alimento(String nome, double preco, Imposto imposto) {
        super(nome, preco, imposto);
    }

    @Override
    public String exibirDetalhes() {
        return("Alimento: " + this.nome + " | Preço Final (" + this.imposto.getSigla() + "): R$ " + this.imposto.calcular(this.precoBase));
    }
}
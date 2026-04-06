package com.example;

public class Eletronico extends Produto {

    public Eletronico(String nome, double preco, Imposto imposto) {
        super(nome, preco, imposto);
    }

    @Override
    public String exibirDetalhes() {
        return "Eletrônico: " + this.nome + " | Preço Final (" + this.imposto.getSigla() + "): R$ " + this.imposto.calcular(this.precoBase);
    }
}

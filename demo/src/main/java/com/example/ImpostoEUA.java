package com.example;

public class ImpostoEUA implements Imposto {
    public double calcular(double preco){ 
        return preco * 1.07; 
    } // 7% de taxa
    public String getSigla(){ 
        return "USD/Tax";
    }
}
package com.example;

public class ImpostoBrasil implements Imposto {
    public double calcular(double preco){ 
        return preco * 1.20; 
    } 
    public String getSigla(){ 
        return "BRL/ICMS"; 
    }
}

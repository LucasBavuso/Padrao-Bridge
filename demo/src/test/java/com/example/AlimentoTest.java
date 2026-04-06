package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AlimentoTest {

    @Test
    void deveRetornarPrecoFinalAlimentoComImpostoBrasil() {
        Imposto impostoBrasil = new ImpostoBrasil();
        Produto produto = new Alimento("Batata", 100.0f, impostoBrasil);
        assertEquals("Alimento: Batata | Preço Final (BRL/ICMS): R$ 120.0", produto.exibirDetalhes());
    }

    @Test
    void deveRetornarPrecoFinalAlimentoComImpostoEUA() {
        Imposto impostoEUA = new ImpostoEUA();
        Produto produto = new Alimento("Batata", 100.0f, impostoEUA);
        assertEquals("Alimento: Batata | Preço Final (USD/Tax): R$ 107.0", produto.exibirDetalhes());
    }

}

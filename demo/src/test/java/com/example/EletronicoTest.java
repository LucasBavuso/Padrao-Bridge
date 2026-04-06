package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class EletronicoTest {

    @Test
    void deveRetornarPrecoFinalEletronicoComImpostoBrasil() {
        Imposto impostoBrasil = new ImpostoBrasil();
        Produto produto = new Eletronico("Smartphone", 1000.0f, impostoBrasil);
        assertEquals("Eletrônico: Smartphone | Preço Final (BRL/ICMS): R$ 1200.0", produto.exibirDetalhes());
    }

    @Test
    void deveRetornarPrecoFinalEletronicoComImpostoEUA() {
        Imposto impostoEUA = new ImpostoEUA();
        Produto produto = new Eletronico("Smartphone", 1000.0f, impostoEUA);
        assertEquals("Eletrônico: Smartphone | Preço Final (USD/Tax): R$ 1070.0", produto.exibirDetalhes());
    }

}

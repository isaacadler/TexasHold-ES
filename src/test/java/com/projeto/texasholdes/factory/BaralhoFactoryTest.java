package com.projeto.texasholdes.factory;

import com.projeto.texasholdes.entity.Carta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BaralhoFactoryTest {

    private final BaralhoFactory factory = new BaralhoFactory(new CartaFactory());

    @Test
    @DisplayName("Deve fabricar baralho completo com 52 cartas únicas")
    void deveFabricarBaralhoCompleto() {
        List<Carta> baralho = factory.criarBaralhoCompleto();

        assertEquals(52, baralho.size());
        assertEquals(52, new HashSet<>(baralho).size());
    }

    @Test
    @DisplayName("Deve fabricar baralho com 13 cartas de cada naipe")
    void deveTer13CartasPorNaipe() {
        List<Carta> baralho = factory.criarBaralhoCompleto();

        for (String naipe : CartaFactory.NAIPES) {
            assertEquals(13, baralho.stream().filter(c -> c.getNaipe().equals(naipe)).count());
        }
    }

    @Test
    @DisplayName("Deve fabricar baralho embaralhado mantendo as 52 cartas únicas")
    void deveFabricarBaralhoEmbaralhado() {
        List<Carta> baralho = factory.criarBaralhoEmbaralhado();

        assertEquals(52, baralho.size());
        assertEquals(52, new HashSet<>(baralho).size());
    }

    @Test
    @DisplayName("Deve embaralhar de forma determinística com a mesma semente e alterar a ordem original")
    void deveEmbaralharComSementeDeterministica() {
        List<Carta> a = factory.criarBaralhoEmbaralhado(new Random(42));
        List<Carta> b = factory.criarBaralhoEmbaralhado(new Random(42));

        assertEquals(a, b);
        assertNotEquals(factory.criarBaralhoCompleto(), a);
    }
}
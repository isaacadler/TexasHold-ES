package com.projeto.texasholdes.factory;

import com.projeto.texasholdes.entity.Carta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CartaFactoryTest {

    private final CartaFactory factory = new CartaFactory();

    @Test
    @DisplayName("Deve criar carta válida a partir de valor e naipe")
    void deveCriarCartaValida() {
        Carta carta = factory.criar("Ás", "Espadas");

        assertEquals("Ás", carta.getValor());
        assertEquals("Espadas", carta.getNaipe());
    }

    @Test
    @DisplayName("Deve rejeitar valor de carta inválido")
    void deveRejeitarValorInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> factory.criar("Coringa", "Copas"));
        assertEquals("Valor de carta inválido: Coringa", ex.getMessage());
    }

    @Test
    @DisplayName("Deve rejeitar naipe inválido")
    void deveRejeitarNaipeInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> factory.criar("2", "Estrelas"));
        assertEquals("Naipe inválido: Estrelas", ex.getMessage());
    }

    @Test
    @DisplayName("Deve criar carta a partir do texto 'valor de naipe'")
    void deveCriarCartaDeTexto() {
        assertEquals(new Carta("Rei", "Copas"), factory.criarDeTexto("Rei de Copas"));
    }

    @Test
    @DisplayName("Deve criar a mão do jogador a partir do texto persistido")
    void deveCriarMaoDeTexto() {
        List<Carta> mao = factory.criarMao("Ás de Espadas, Rei de Copas");

        assertEquals(List.of(new Carta("Ás", "Espadas"), new Carta("Rei", "Copas")), mao);
    }

    @Test
    @DisplayName("Deve retornar mão vazia para texto nulo, vazio ou só com separadores")
    void deveRetornarMaoVazia() {
        assertTrue(factory.criarMao(null).isEmpty());
        assertTrue(factory.criarMao("  ").isEmpty());
        assertTrue(factory.criarMao(" , ").isEmpty());
    }
}
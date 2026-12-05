package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PokerStrategyChainTest {

    private final RegraPokerStrategy regraPokerStrategy = new RegraPokerStrategy();

    @Test
    @DisplayName("Deve tratar lista vazia ou nula sem lançar exceção")
    void deveTratarListaVaziaOuNula() {
        ResultadoAvaliacaoMao resVazia = regraPokerStrategy.avaliar(List.of());
        assertEquals(TipoCombinacao.CARTA_ALTA, resVazia.getCombinacao());
        assertEquals(0, resVazia.getPontuacaoTotal());
        assertEquals("Sem cartas", resVazia.getDescricao());

        ResultadoAvaliacaoMao resNula = regraPokerStrategy.avaliar(null);
        assertEquals(0, resNula.getPontuacaoTotal());
    }

    @Test
    @DisplayName("Elo 1: deve identificar Royal Flush")
    void deveAvaliarRoyalFlush() {
        List<Carta> cartas = List.of(
                new Carta("10", "Copas"),
                new Carta("Valete", "Copas"),
                new Carta("Dama", "Copas"),
                new Carta("Rei", "Copas"),
                new Carta("Ás", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.ROYAL_FLUSH, res.getCombinacao());
        assertEquals(1000000, res.getPontuacaoTotal());
        assertEquals("Royal Flush", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 2: deve identificar Straight Flush")
    void deveAvaliarStraightFlush() {
        List<Carta> cartas = List.of(
                new Carta("9", "Espadas"),
                new Carta("8", "Espadas"),
                new Carta("7", "Espadas"),
                new Carta("6", "Espadas"),
                new Carta("5", "Espadas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.STRAIGHT_FLUSH, res.getCombinacao());
        assertEquals(900009, res.getPontuacaoTotal());
        assertEquals("Straight Flush ao 9", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 3: deve identificar Quadra")
    void deveAvaliarQuadra() {
        List<Carta> cartas = List.of(
                new Carta("Rei", "Copas"),
                new Carta("Rei", "Espadas"),
                new Carta("Rei", "Ouros"),
                new Carta("Rei", "Paus"),
                new Carta("2", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.QUADRA, res.getCombinacao());
        assertEquals(801300, res.getPontuacaoTotal());
        assertEquals("Quadra de 13", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 4: deve identificar Full House")
    void deveAvaliarFullHouse() {
        List<Carta> cartas = List.of(
                new Carta("10", "Copas"),
                new Carta("10", "Espadas"),
                new Carta("10", "Ouros"),
                new Carta("4", "Paus"),
                new Carta("4", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.FULL_HOUSE, res.getCombinacao());
        assertEquals(701004, res.getPontuacaoTotal());
        assertEquals("Full House de 10 com 4", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 5: deve identificar Flush")
    void deveAvaliarFlush() {
        List<Carta> cartas = List.of(
                new Carta("2", "Ouros"),
                new Carta("5", "Ouros"),
                new Carta("8", "Ouros"),
                new Carta("Valete", "Ouros"),
                new Carta("Rei", "Ouros")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.FLUSH, res.getCombinacao());
        assertEquals(600013, res.getPontuacaoTotal());
        assertEquals("Flush de Ouros", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 6: deve identificar Straight")
    void deveAvaliarStraight() {
        List<Carta> cartas = List.of(
                new Carta("9", "Copas"),
                new Carta("8", "Espadas"),
                new Carta("7", "Ouros"),
                new Carta("6", "Paus"),
                new Carta("5", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.STRAIGHT, res.getCombinacao());
        assertEquals(500009, res.getPontuacaoTotal());
        assertEquals("Straight com carta mais alta 9", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 7: deve identificar Trinca")
    void deveAvaliarTrinca() {
        List<Carta> cartas = List.of(
                new Carta("7", "Copas"),
                new Carta("7", "Espadas"),
                new Carta("7", "Ouros"),
                new Carta("2", "Paus"),
                new Carta("3", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.TRINCA, res.getCombinacao());
        assertEquals(400700, res.getPontuacaoTotal());
        assertEquals("Trinca de 7", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 8: deve identificar Dois Pares")
    void deveAvaliarDoisPares() {
        List<Carta> cartas = List.of(
                new Carta("Valete", "Copas"),
                new Carta("Valete", "Espadas"),
                new Carta("4", "Ouros"),
                new Carta("4", "Paus"),
                new Carta("2", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.DOIS_PARES, res.getCombinacao());
        assertEquals(301104, res.getPontuacaoTotal());
        assertEquals("Dois Pares de 11 e 4", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 9: deve identificar Um Par")
    void deveAvaliarUmPar() {
        List<Carta> cartas = List.of(
                new Carta("8", "Copas"),
                new Carta("8", "Espadas"),
                new Carta("2", "Ouros"),
                new Carta("3", "Paus"),
                new Carta("5", "Copas")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.UM_PAR, res.getCombinacao());
        assertEquals(200800, res.getPontuacaoTotal());
        assertEquals("Um Par de 8", res.getDescricao());
    }

    @Test
    @DisplayName("Elo 10: deve identificar Carta Alta")
    void deveAvaliarCartaAlta() {
        List<Carta> cartas = List.of(
                new Carta("Ás", "Copas"),
                new Carta("4", "Espadas"),
                new Carta("7", "Ouros")
        );

        ResultadoAvaliacaoMao res = regraPokerStrategy.avaliar(cartas);

        assertEquals(TipoCombinacao.CARTA_ALTA, res.getCombinacao());
        assertEquals(100014, res.getPontuacaoTotal());
        assertEquals("Carta Alta: Ás", res.getDescricao());
    }
}
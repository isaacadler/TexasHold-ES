package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class RegraPokerStrategy implements AvaliadorMaoStrategy {

    private final RegraMaoHandler primeiraRegra;

    public RegraPokerStrategy() {
        this.primeiraRegra = new RoyalFlushHandler();
        this.primeiraRegra
                .encadear(new StraightFlushHandler())
                .encadear(new QuadraHandler())
                .encadear(new FullHouseHandler())
                .encadear(new FlushHandler())
                .encadear(new StraightHandler())
                .encadear(new TrincaHandler())
                .encadear(new DoisParesHandler())
                .encadear(new UmParHandler())
                .encadear(new CartaAltaHandler());
    }

    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> cartas) {
        if (cartas == null || cartas.isEmpty()) {
            return ResultadoAvaliacaoMao.builder()
                    .combinacao(TipoCombinacao.CARTA_ALTA)
                    .pontuacaoTotal(0)
                    .cartasRelevantes(List.of())
                    .descricao("Sem cartas")
                    .build();
        }

        List<Carta> ordenadas = cartas.stream()
                .sorted(Comparator.comparingInt(Carta::getValorNumerico).reversed())
                .toList();

        return primeiraRegra.avaliar(ordenadas);
    }
}
package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class RegraMaoHandler {

    protected RegraMaoHandler proximo;

    public RegraMaoHandler encadear(RegraMaoHandler proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas);

    protected ResultadoAvaliacaoMao passarProximo(List<Carta> ordenadas) {
        if (proximo != null) {
            return proximo.avaliar(ordenadas);
        }
        throw new IllegalStateException("Nenhuma regra da cadeia avaliou a mão.");
    }

    protected boolean ehMesmoNaipe(List<Carta> cartas) {
        return cartas.stream().map(Carta::getNaipe).distinct().count() == 1 && cartas.size() >= 5;
    }

    protected boolean ehSequencia(List<Carta> ordenadas) {
        if (ordenadas.size() < 5) {
            return false;
        }
        for (int i = 0; i < ordenadas.size() - 1; i++) {
            if (ordenadas.get(i).getValorNumerico() - ordenadas.get(i + 1).getValorNumerico() != 1) {
                return false;
            }
        }
        return true;
    }

    protected List<Map.Entry<Integer, Long>> agruparValores(List<Carta> ordenadas) {
        Map<Integer, Long> contagemValores = ordenadas.stream()
                .collect(Collectors.groupingBy(Carta::getValorNumerico, Collectors.counting()));

        return contagemValores.entrySet().stream()
                .sorted((e1, e2) -> {
                    int cmp = Long.compare(e2.getValue(), e1.getValue());
                    return cmp != 0 ? cmp : Integer.compare(e2.getKey(), e1.getKey());
                })
                .toList();
    }

    protected ResultadoAvaliacaoMao buildResultado(TipoCombinacao tipo, int score, List<Carta> cartas, String desc) {
        return ResultadoAvaliacaoMao.builder()
                .combinacao(tipo)
                .pontuacaoTotal(score)
                .cartasRelevantes(cartas)
                .descricao(desc)
                .build();
    }
}
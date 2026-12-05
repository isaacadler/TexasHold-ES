package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;

public class StraightHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
        if (ehSequencia(ordenadas)) {
            int score = 500000 + ordenadas.get(0).getValorNumerico();
            return buildResultado(TipoCombinacao.STRAIGHT, score, ordenadas, "Straight com carta mais alta " + ordenadas.get(0).getValor());
        }
        return passarProximo(ordenadas);
    }
}
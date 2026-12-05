package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;

public class StraightFlushHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
        if (ehMesmoNaipe(ordenadas) && ehSequencia(ordenadas)) {
            int score = 900000 + ordenadas.get(0).getValorNumerico();
            return buildResultado(TipoCombinacao.STRAIGHT_FLUSH, score, ordenadas, "Straight Flush ao " + ordenadas.get(0).getValor());
        }
        return passarProximo(ordenadas);
    }
}
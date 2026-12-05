package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;

public class RoyalFlushHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
        if (ehMesmoNaipe(ordenadas) && ehSequencia(ordenadas) && ordenadas.get(0).getValorNumerico() == 14) {
            return buildResultado(TipoCombinacao.ROYAL_FLUSH, 1000000, ordenadas, "Royal Flush");
        }
        return passarProximo(ordenadas);
    }
}
package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;

public class FlushHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
        if (ehMesmoNaipe(ordenadas)) {
            int score = 600000 + ordenadas.get(0).getValorNumerico();
            return buildResultado(TipoCombinacao.FLUSH, score, ordenadas, "Flush de " + ordenadas.get(0).getNaipe());
        }
        return passarProximo(ordenadas);
    }
}
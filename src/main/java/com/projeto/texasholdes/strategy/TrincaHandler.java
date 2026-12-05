package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;
import java.util.Map;

public class TrincaHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
    		List<Map.Entry<Integer, Long>> grupos = agruparValores(ordenadas);
        if (grupos.get(0).getValue() == 3) {
            int valTrinca = grupos.get(0).getKey();
            int score = 400000 + valTrinca * 100;
            return buildResultado(TipoCombinacao.TRINCA, score, ordenadas, "Trinca de " + valTrinca);
        }
        return passarProximo(ordenadas);
    }
}
package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;
import java.util.Map;

public class FullHouseHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
    		List<Map.Entry<Integer, Long>> grupos = agruparValores(ordenadas);
        if (grupos.size() >= 2 && grupos.get(0).getValue() == 3 && grupos.get(1).getValue() >= 2) {
            int valTrinca = grupos.get(0).getKey();
            int valPar = grupos.get(1).getKey();
            int score = 700000 + valTrinca * 100 + valPar;
            return buildResultado(TipoCombinacao.FULL_HOUSE, score, ordenadas, "Full House de " + valTrinca + " com " + valPar);
        }
        return passarProximo(ordenadas);
    }
}
package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;
import java.util.Map;

public class UmParHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
    		List<Map.Entry<Integer, Long>> grupos = agruparValores(ordenadas);
        if (grupos.get(0).getValue() == 2) {
            int valPar = grupos.get(0).getKey();
            int score = 200000 + valPar * 100;
            return buildResultado(TipoCombinacao.UM_PAR, score, ordenadas, "Um Par de " + valPar);
        }
        return passarProximo(ordenadas);
    }
}
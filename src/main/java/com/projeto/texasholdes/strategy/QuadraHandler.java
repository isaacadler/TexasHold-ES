package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;
import java.util.Map;

public class QuadraHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
    		List<Map.Entry<Integer, Long>> grupos = agruparValores(ordenadas);
        if (grupos.get(0).getValue() == 4) {
            int valQuadra = grupos.get(0).getKey();
            int score = 800000 + valQuadra * 100;
            return buildResultado(TipoCombinacao.QUADRA, score, ordenadas, "Quadra de " + valQuadra);
        }
        return passarProximo(ordenadas);
    }
}
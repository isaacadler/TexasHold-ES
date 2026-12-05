package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;
import java.util.Map;

public class DoisParesHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
    		List<Map.Entry<Integer, Long>> grupos = agruparValores(ordenadas);
        if (grupos.size() >= 2 && grupos.get(0).getValue() == 2 && grupos.get(1).getValue() == 2) {
            int p1 = grupos.get(0).getKey();
            int p2 = grupos.get(1).getKey();
            int score = 300000 + p1 * 100 + p2;
            return buildResultado(TipoCombinacao.DOIS_PARES, score, ordenadas, "Dois Pares de " + p1 + " e " + p2);
        }
        return passarProximo(ordenadas);
    }
}
package com.projeto.texasholdes.strategy;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.entity.TipoCombinacao;
import java.util.List;

public class CartaAltaHandler extends RegraMaoHandler {
    @Override
    public ResultadoAvaliacaoMao avaliar(List<Carta> ordenadas) {
        int valAlta = ordenadas.get(0).getValorNumerico();
        int score = 100000 + valAlta;
        return buildResultado(TipoCombinacao.CARTA_ALTA, score, ordenadas, "Carta Alta: " + ordenadas.get(0).getValor());
    }
}
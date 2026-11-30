package com.projeto.texasholdes.factory;

import com.projeto.texasholdes.entity.Carta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class BaralhoFactory {

    private final CartaFactory cartaFactory;

    public List<Carta> criarBaralhoCompleto() {
        List<Carta> baralho = new ArrayList<>();
        for (String naipe : CartaFactory.NAIPES) {
            for (String valor : CartaFactory.VALORES) {
                baralho.add(cartaFactory.criar(valor, naipe));
            }
        }
        return baralho;
    }

    public List<Carta> criarBaralhoEmbaralhado() {
        return criarBaralhoEmbaralhado(new SecureRandom());
    }

    public List<Carta> criarBaralhoEmbaralhado(Random random) {
        List<Carta> baralho = criarBaralhoCompleto();
        Collections.shuffle(baralho, random);
        return baralho;
    }
}
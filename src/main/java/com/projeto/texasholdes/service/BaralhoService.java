package com.projeto.texasholdes.service;

import com.projeto.texasholdes.entity.Carta;
import com.projeto.texasholdes.factory.BaralhoFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BaralhoService {

    private final BaralhoFactory baralhoFactory;

    public List<Carta> criarBaralhoCompleto() {
        return baralhoFactory.criarBaralhoCompleto();
    }
    public List<Carta> criarBaralhoEmbaralhado() {
        return baralhoFactory.criarBaralhoEmbaralhado();
    }
}


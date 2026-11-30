package com.projeto.texasholdes.factory;

import com.projeto.texasholdes.entity.Carta;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class CartaFactory {

    public static final List<String> NAIPES = List.of("Copas", "Espadas", "Ouros", "Paus");
    public static final List<String> VALORES = List.of(
            "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valete", "Dama", "Rei", "Ás");

    public Carta criar(String valor, String naipe) {
        if (!VALORES.contains(valor)) {
            throw new IllegalArgumentException("Valor de carta inválido: " + valor);
        }
        if (!NAIPES.contains(naipe)) {
            throw new IllegalArgumentException("Naipe inválido: " + naipe);
        }
        return new Carta(valor, naipe);
    }

    public Carta criarDeTexto(String cartaStr) {
        return Carta.parse(cartaStr);
    }

    public List<Carta> criarMao(String cartasStr) {
        if (cartasStr == null || cartasStr.isBlank()) {
            return List.of();
        }
        return Arrays.stream(cartasStr.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(this::criarDeTexto)
                .toList();
    }
}
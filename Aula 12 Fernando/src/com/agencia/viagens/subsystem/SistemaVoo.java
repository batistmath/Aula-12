package com.agencia.viagens.subsystem;

import java.util.List;

public class SistemaVoo {
    public double reservarPoltronas(List<String> assentos) {
        double totalVoo = 0;
        for (String assento : assentos) {
            int fileira = Integer.parseInt(assento.replaceAll("[^0-9]", ""));
            double precoBase = 500.0;
            
            if (fileira >= 1 && fileira <= 3) {
                totalVoo += (precoBase * 3.5) * 2.5;
            } else if (fileira >= 4 && fileira <= 8) {
                totalVoo += precoBase * 3.5;
            } else {
                totalVoo += precoBase;
            }
        }
        return totalVoo;
    }
}
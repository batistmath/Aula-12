package com.agencia.viagens.subsystem;

public class SistemaHotel {
    public double reservarQuarto(String tipo, int quantidadePessoas, int diarias) {
        double precoPessoa = 200.0;
        
        if (tipo.equalsIgnoreCase("Executivo")) {
            precoPessoa = 200.0 * 1.5;
        } else if (tipo.equalsIgnoreCase("Suite Presidencial")) {
            precoPessoa = (200.0 * 1.5) * 3.0;
        }
        
        return precoPessoa * quantidadePessoas * diarias;
    }
}
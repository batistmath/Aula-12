package com.agencia.viagens.subsystem;

public class SistemaCarro {
    public double alugarCarro(String tipo, int diarias) {
        double precoDiaria = 150.0;
        
        if (tipo.equalsIgnoreCase("Executiva")) {
            precoDiaria = 300.0;
        } else if (tipo.equalsIgnoreCase("Luxo")) {
            precoDiaria = 600.0;
        }
        
        return precoDiaria * diarias;
    }
}
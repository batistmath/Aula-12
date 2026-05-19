package com.agencia.viagens.model;

public class RetornoPagamento {
    private double valorFinal;
    private double diferenca;

    public RetornoPagamento(double valorFinal, double diferenca) {
        this.valorFinal = valorFinal;
        this.diferenca = diferenca;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public double getDiferenca() {
        return diferenca;
    }
}
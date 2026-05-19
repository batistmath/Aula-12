package com.agencia.viagens.subsystem;

import com.agencia.viagens.model.RetornoPagamento;

public class SistemaPagamento {
    public RetornoPagamento processarPagamento(double valorBase, String metodo, int parcelas) {
        double diferenca = 0;
        
        if (metodo.equalsIgnoreCase("PIX")) {
            diferenca = -(valorBase * 0.10);
        } else if (metodo.equalsIgnoreCase("Boleto")) {
            diferenca = -(valorBase * 0.05);
        } else if (metodo.equalsIgnoreCase("Credito") && parcelas > 1) {
            diferenca = valorBase * 0.0399 * (parcelas - 1);
        }
        
        double valorFinal = valorBase + diferenca;
        return new RetornoPagamento(valorFinal, diferenca);
    }
}
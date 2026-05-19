package com.agencia.viagens.facade;

import com.agencia.viagens.model.Pessoa;
import com.agencia.viagens.model.RetornoPagamento;
import com.agencia.viagens.subsystem.SistemaCarro;
import com.agencia.viagens.subsystem.SistemaHotel;
import com.agencia.viagens.subsystem.SistemaPagamento;
import com.agencia.viagens.subsystem.SistemaVoo;

import java.util.List;

public class PacoteViagemFacade {
    private SistemaVoo sistemaVoo;
    private SistemaHotel sistemaHotel;
    private SistemaCarro sistemaCarro;
    private SistemaPagamento sistemaPagamento;

    public PacoteViagemFacade() {
        this.sistemaVoo = new SistemaVoo();
        this.sistemaHotel = new SistemaHotel();
        this.sistemaCarro = new SistemaCarro();
        this.sistemaPagamento = new SistemaPagamento();
    }

    public void comprarPacote(List<Pessoa> pessoas, List<String> assentos, 
                              String tipoQuarto, int diariasHotel, 
                              String tipoCarro, int diariasCarro, 
                              String metodoPagamento, int parcelas) {
        
        double valorVoos = sistemaVoo.reservarPoltronas(assentos);
        double valorHotel = sistemaHotel.reservarQuarto(tipoQuarto, pessoas.size(), diariasHotel);
        double valorCarro = sistemaCarro.alugarCarro(tipoCarro, diariasCarro);
        
        double valorTotalBase = valorVoos + valorHotel + valorCarro;
        
        RetornoPagamento resultadoPagamento = sistemaPagamento.processarPagamento(valorTotalBase, metodoPagamento, parcelas);

        imprimirRecibo(pessoas, assentos, tipoQuarto, tipoCarro, metodoPagamento, parcelas, valorTotalBase, resultadoPagamento);
    }

    private void imprimirRecibo(List<Pessoa> pessoas, List<String> assentos, 
                                String tipoQuarto, String tipoCarro, 
                                String metodoPagamento, int parcelas, 
                                double valorTotalBase, RetornoPagamento resultadoPagamento) {
        
        System.out.println("==============================================");
        System.out.println("DADOS DOS COMPRADORES");
        for (Pessoa p : pessoas) {
            System.out.println("- Nome: " + p.getNome() + " | CPF: " + p.getCpf());
        }
        
        System.out.println("\nDADOS DA COMPRA");
        System.out.println("- Poltronas: " + String.join(", ", assentos));
        System.out.println("- Quarto de Hotel: " + tipoQuarto);
        System.out.println("- Carro Alugado: " + tipoCarro);
        
        String infoPagamento = metodoPagamento.equalsIgnoreCase("Credito") ? metodoPagamento + " em " + parcelas + "x" : metodoPagamento;
        System.out.println("- Forma de Pagamento: " + infoPagamento);
        
        System.out.println("\nRESUMO FINANCEIRO");
        System.out.printf("- Valor Base do Pacote: R$ %.2f\n", valorTotalBase);
        
        if (resultadoPagamento.getDiferenca() < 0) {
            System.out.printf("- Desconto Aplicado: R$ %.2f\n", Math.abs(resultadoPagamento.getDiferenca()));
        } else if (resultadoPagamento.getDiferenca() > 0) {
            System.out.printf("- Acrescimo (Juros): R$ %.2f\n", resultadoPagamento.getDiferenca());
        }
        
        System.out.printf("- VALOR FINAL: R$ %.2f\n", resultadoPagamento.getValorFinal());
        System.out.println("==============================================\n");
    }
}
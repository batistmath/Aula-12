package com.agencia.viagens;

import com.agencia.viagens.facade.PacoteViagemFacade;
import com.agencia.viagens.model.Pessoa;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PacoteViagemFacade pacoteFacade = new PacoteViagemFacade();

        List<Pessoa> familia = Arrays.asList(
            new Pessoa("Carlos Silva", "111.222.333-44"),
            new Pessoa("Ana Silva", "555.666.777-88")
        );

        List<String> assentosEscolhidos = Arrays.asList("4A", "4B");

        pacoteFacade.comprarPacote(
            familia,
            assentosEscolhidos,
            "Suite Presidencial",
            5,
            "Luxo",
            5,
            "Credito",
            6
        );
        
        List<Pessoa> viajanteSolo = Arrays.asList(
            new Pessoa("Marcos Pereira", "999.888.777-66")
        );
        
        List<String> assentoSolo = Arrays.asList("15C");

        pacoteFacade.comprarPacote(
            viajanteSolo,
            assentoSolo,
            "Simples",
            3,
            "Economica",
            3,
            "PIX",
            1
        );
    }
}
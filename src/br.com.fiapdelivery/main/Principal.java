package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE LOGÍSTICA - TESTE DE VALIDAÇÃO ===\n");

        Caminhao caminhaoTeste = new Caminhao("BRA1234", -100.0, 1);

        Moto motoEntrega = new Moto("MOT9999", 50.0, true);

        Pacote pac = new Pacote("BR777", 250.50, "Em processamento");

        System.out.println("\n--- Teste de Rota com Moto ---");
        Rota rotaMoto = new Rota(pac, motoEntrega);
        rotaMoto.entregarPacote();

        System.out.println("--- Teste de Rota com Caminhão ---");
        caminhaoTeste.setCapacidade(1500.0);
        caminhaoTeste.setEixos(3);

        Rota rotaCaminhao = new Rota(pac, caminhaoTeste);
        rotaCaminhao.entregarPacote();

        System.out.println("Atualizando status do pacote...");
        pac.alterarStatus("Entregue");
        System.out.println("Novo status: " + pac.getStatus());
    }
}
package br.com.fiapdelivery.model;

public class Rota {
    private Pacote pacote;
    private Veiculo veiculo; // Agora aceita TANTO Caminhao quanto Moto!

    public Rota (Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void entregarPacote() {
        System.out.println("----- Iniciando processo de entrega do pacote -----");

        System.out.println("\nInformações da Entrega\n");
        System.out.println("Código do pacote: " + pacote.getCodigo());
        System.out.println("Preço do pacote: " + pacote.getPreco());
        System.out.println("Status do pacote: " + pacote.getStatus());
        System.out.println("Veículo da entrega: " + veiculo.getPlaca());

        System.out.println("------------------------------\n");
    }
}

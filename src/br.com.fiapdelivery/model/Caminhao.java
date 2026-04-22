package br.com.fiapdelivery.model;

public class Caminhao extends Veiculo {

    private int eixos;

    public Caminhao (String placa, double capacidade, int eixos) {
        super(placa, capacidade);
        setEixos(eixos);
    }

    public void setEixos(int eixos) {
        if (eixos >= 2) {
            this.eixos = eixos;
        } else {
            System.out.println("Erro: O caminhão não pode ter menos de 2 eixos!\n");
        }
    }

    public int getEixos() {
        return eixos;
    }
}
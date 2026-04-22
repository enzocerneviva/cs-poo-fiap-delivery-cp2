package br.com.fiapdelivery.model;

public class Moto extends Veiculo{

    private boolean bau;

    public Moto (String placa, double capacidade, boolean bau) {
        super(placa, capacidade);
        setBau(bau);
    }

    public void setBau (boolean bau) {
        this.bau = bau;
    }

    public boolean getBau () {
        return bau;
    }
}

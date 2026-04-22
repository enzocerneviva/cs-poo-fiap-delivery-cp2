package br.com.fiapdelivery.model;

public class Pacote {
    private String codigo;
    private double preco;
    private String status;

    public Pacote (String codigo, double preco, String status) {
        setCodigo(codigo);
        setPreco(preco);
        setStatus(status);
    }

    public void alterarStatus(String novoStatus) {
        status = novoStatus;
    }

    private void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    private void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}

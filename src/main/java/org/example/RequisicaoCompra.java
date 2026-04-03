package org.example;

public class RequisicaoCompra {
    private double quantidade;
    private String proposito;

    public RequisicaoCompra(double quantidade, String proposito){
        this.quantidade = quantidade;
        this.proposito = proposito;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    public String getProposito() {
        return proposito;
    }

    public void setProposito(String proposito) {
        this.proposito = proposito;
    }
}

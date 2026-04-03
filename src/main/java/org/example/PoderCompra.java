package org.example;

abstract class PoderCompra {

    protected static final double BASE = 500;
    protected PoderCompra sucessor;

    abstract protected double getPermitido();
    abstract protected String getRegra();

    public PoderCompra getSucessor() {
        return sucessor;
    }

    public void setSucessor(PoderCompra sucessor) {
        this.sucessor = sucessor;
    }

    public void processaRequisicao(RequisicaoCompra requisicao){
        if(requisicao.getQuantidade() < this.getPermitido()){
            System.out.println("O " + this.getRegra() + " vai aprovar R$ " + requisicao.getQuantidade());
        } else if (sucessor != null) {
            sucessor.processaRequisicao(requisicao);
        }
    }
}

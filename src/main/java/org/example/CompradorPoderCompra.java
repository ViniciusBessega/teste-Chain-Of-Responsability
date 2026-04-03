package org.example;

public class CompradorPoderCompra extends PoderCompra{
    @Override
    protected double getPermitido() {
        return BASE * 10;
    }

    @Override
    protected String getRegra(){
        return "Comprador";
    }
}

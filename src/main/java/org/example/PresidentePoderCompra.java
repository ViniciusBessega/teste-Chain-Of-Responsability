package org.example;

public class PresidentePoderCompra extends PoderCompra{
    @Override
    protected double getPermitido() {
        return BASE * 10000;
    }

    @Override
    protected String getRegra(){
        return "Presidente";
    }
}


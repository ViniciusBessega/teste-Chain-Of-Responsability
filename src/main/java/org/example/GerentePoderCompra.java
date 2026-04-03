package org.example;

public class GerentePoderCompra extends PoderCompra{
    @Override
    protected double getPermitido() {
        return BASE * 40;
    }

    @Override
    protected String getRegra(){
        return "Gerente";
    }
}


package org.example;

public class DiretorPoderCompra extends PoderCompra{
    @Override
    protected double getPermitido() {
        return BASE * 100;
    }

    @Override
    protected String getRegra(){
        return "Diretor";
    }

}

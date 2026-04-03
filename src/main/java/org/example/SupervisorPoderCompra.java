package org.example;

public class SupervisorPoderCompra extends PoderCompra{
    @Override
    protected double getPermitido(){
        return BASE * 20;
    }

    @Override
    protected String getRegra(){
        return "Supervisor";
    }
}

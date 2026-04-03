package org.example;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        PresidentePoderCompra ppc =  new PresidentePoderCompra();
        DiretorPoderCompra dpc =  new DiretorPoderCompra();
        GerentePoderCompra gpc =  new GerentePoderCompra();
        SupervisorPoderCompra spc =  new SupervisorPoderCompra();
        CompradorPoderCompra cpc =  new CompradorPoderCompra();

        cpc.setSucessor(spc);
        spc.setSucessor(gpc);
        gpc.setSucessor(dpc);
        dpc.setSucessor(ppc);
        ppc.setSucessor(null);

        Scanner sc = new Scanner(System.in);
        double d;

        System.out.println("Digite o valor da compra: ");

        d = sc.nextDouble();

        cpc.processaRequisicao(new RequisicaoCompra(d, "normalizar estoque"));

        sc.close();
    }
}

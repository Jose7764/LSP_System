package service;

import estrategias.EstrategiaDeFrete;
import model.Pedido;

public class ProcessadorDePagamento {

    public void processar(Pedido pedido, EstrategiaDeFrete estrategia) {

        double valorFinal = estrategia.calcularValorFinal(pedido);

        System.out.println("Valor bruto: " + pedido.getValorBruto());
        System.out.println("Valor final: " + valorFinal);
    }
}
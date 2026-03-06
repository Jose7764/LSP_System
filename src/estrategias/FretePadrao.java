package estrategias;

import model.Pedido;

public class FretePadrao implements EstrategiaDeFrete {

    private double valorFrete;

    public FretePadrao(double valorFrete) {
        this.valorFrete = valorFrete;
    }

    public double calcularValorFinal(Pedido pedido) {
        return pedido.getValorBruto() + valorFrete;
    }
}
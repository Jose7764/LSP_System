package estrategias;

import model.Pedido;

public class FreteGratis implements EstrategiaDeFrete {

    public double calcularValorFinal(Pedido pedido) {
        return pedido.getValorBruto();
    }
}
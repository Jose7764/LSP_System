import estrategias.EstrategiaDeFrete;
import estrategias.FreteGratis;
import estrategias.FretePadrao;
import model.Pedido;
import service.ProcessadorDePagamento;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(100);

        ProcessadorDePagamento processador = new ProcessadorDePagamento();

        EstrategiaDeFrete fretePadrao = new FretePadrao(20);
        EstrategiaDeFrete freteGratis = new FreteGratis();

        processador.processar(pedido, fretePadrao);

        processador.processar(pedido, freteGratis);
    }
}
package padroescomportamentais.iterator;

import java.util.Iterator;

public class ResumoPedido {

    public static Double calcularValorTotal(CarrinhoCompras carrinho) {
        double total = 0.0;
        for (Produto produto : carrinho) {
            total += produto.getPreco();
        }
        return total;
    }

    public static Integer contarTotalItens(CarrinhoCompras carrinho) {
        int quantidade = 0;
        for (Iterator<Produto> it = carrinho.iterator(); it.hasNext(); ) {
            it.next();
            quantidade++;
        }
        return quantidade;
    }
}

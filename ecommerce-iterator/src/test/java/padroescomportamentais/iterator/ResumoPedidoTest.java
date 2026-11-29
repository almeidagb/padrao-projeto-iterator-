package padroescomportamentais.iterator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResumoPedidoTest {

    @Test
    void deveCalcularValorTotalDoCarrinho() {
        CarrinhoCompras carrinho = new CarrinhoCompras(
                new Produto("Teclado Mecânico", 350.0),
                new Produto("Mouse Gamer", 180.0),
                new Produto("Mousepad", 70.0)
        );
        assertEquals(600.0, ResumoPedido.calcularValorTotal(carrinho));
    }

    @Test
    void deveContarTotalDeItensDoCarrinho() {
        CarrinhoCompras carrinho = new CarrinhoCompras(
                new Produto("Teclado Mecânico", 350.0),
                new Produto("Mouse Gamer", 180.0),
                new Produto("Mousepad", 70.0)
        );
        assertEquals(3, ResumoPedido.contarTotalItens(carrinho));
    }
}

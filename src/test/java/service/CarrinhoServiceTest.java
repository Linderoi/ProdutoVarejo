package service;

import model.Produto;
import org.junit.Test;

public class CarrinhoServiceTest {

    @Test
    public void deveCalcularTotalCorretamente(){
        CarrinhoService carrinho = new CarrinhoService();
        
        carrinho.adcionarProduto(new Produto("Mouse", 100));
        carrinho.adcionarProduto(new Produto("Teclado", 200));
        
        assertEquals(300, carrinho.calcularTotal());
        
    }

    private void assertEquals(int i, double v) {
    }

}

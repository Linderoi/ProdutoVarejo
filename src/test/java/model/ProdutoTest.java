package model;

import org.junit.jupiter.api.Test;

public class ProdutoTest {

    @Test
    void deveAplicarDescontoCorretamente(){
        Produto produto = new Produto("Notebook", 2500);
        produto.aplicarDesconto(10);

        assertEquals(1800, produto.getPreco());
    }

    private void assertEquals(int i, double preco) {
    }

}

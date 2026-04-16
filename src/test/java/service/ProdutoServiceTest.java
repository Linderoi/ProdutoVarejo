package service;

import model.Produto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoServiceTest {

    private final ProdutoService service = new ProdutoService();

    // ========== aplicarDesconto Tests ==========

    @Nested
    @DisplayName("aplicarDesconto edge cases")
    class AplicarDescontoTests {

        @Test
        @DisplayName("aplicarDesconto with null product should not throw exception")
        void aplicarDescontoWithNullProduct() {
            assertDoesNotThrow(() -> service.aplicarDesconto(null, 10));
        }

        @Test
        @DisplayName("aplicarDesconto with valid product and valid percentage should apply discount")
        void aplicarDescontoWithValidProductAndPercentage() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(100.0);
            service.aplicarDesconto(produto, 10);
            assertEquals(90.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with valid product and 0% should not change price")
        void aplicarDescontoWithZeroPercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(100.0);
            service.aplicarDesconto(produto, 0);
            assertEquals(100.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with valid product and negative percentage should not change price")
        void aplicarDescontoWithNegativePercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(100.0);
            service.aplicarDesconto(produto, -20);
            assertEquals(100.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with valid product and 100% should reduce price to zero")
        void aplicarDescontoWith100Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(500.0);
            service.aplicarDesconto(produto, 100);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with valid product and 101% should not change price")
        void aplicarDescontoWith101Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(500.0);
            service.aplicarDesconto(produto, 101);
            assertEquals(500.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with product that has zero price should remain zero")
        void aplicarDescontoOnZeroPriceProduct() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(0.0);
            service.aplicarDesconto(produto, 50);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with product that has null nome should still work")
        void aplicarDescontoProductWithNullNome() {
            Produto produto = new Produto("X", 10);
            // nome is null (constructor bug), but discount should still apply via setPreco
            produto.setPreco(200.0);
            service.aplicarDesconto(produto, 25);
            assertEquals(150.0, produto.getPreco());
            assertNull(produto.getNome());
        }
    }

    // ========== exibirProduto Tests ==========

    @Nested
    @DisplayName("exibirProduto edge cases")
    class ExibirProdutoTests {

        @Test
        @DisplayName("exibirProduto with null product should not throw exception")
        void exibirProdutoWithNullProduct() {
            assertDoesNotThrow(() -> service.exibirProduto(null));
        }

        @Test
        @DisplayName("exibirProduto with product with null nome should not throw exception")
        void exibirProdutoWithNullNome() {
            Produto produto = new Produto("X", 10);
            // nome is null because constructor doesn't assign
            assertDoesNotThrow(() -> service.exibirProduto(produto));
        }

        @Test
        @DisplayName("exibirProduto with product with zero price should not throw exception")
        void exibirProdutoWithZeroPrice() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(0.0);
            assertDoesNotThrow(() -> service.exibirProduto(produto));
        }

        @Test
        @DisplayName("exibirProduto with fully initialized product should not throw exception")
        void exibirProdutoWithFullyInitializedProduct() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Teclado");
            produto.setPreco(150.0);
            assertDoesNotThrow(() -> service.exibirProduto(produto));
        }
    }
}

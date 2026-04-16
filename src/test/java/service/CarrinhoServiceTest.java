package service;

import model.Produto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CarrinhoServiceTest {

    private CarrinhoService carrinho;

    @BeforeEach
    void setUp() {
        carrinho = new CarrinhoService();
    }

    // ========== adcionarProduto Tests ==========

    @Nested
    @DisplayName("adcionarProduto edge cases")
    class AdicionarProdutoTests {

        @Test
        @DisplayName("Adding null product should not add to the cart")
        void addNullProduct() {
            carrinho.adcionarProduto(null);
            assertTrue(carrinho.listarProdutos().isEmpty());
        }

        @Test
        @DisplayName("Adding valid product should increase cart size")
        void addValidProduct() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            produto.setPreco(50.0);
            carrinho.adcionarProduto(produto);
            assertEquals(1, carrinho.listarProdutos().size());
        }

        @Test
        @DisplayName("Adding the same product twice should add two entries")
        void addSameProductTwice() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            produto.setPreco(50.0);
            carrinho.adcionarProduto(produto);
            carrinho.adcionarProduto(produto);
            assertEquals(2, carrinho.listarProdutos().size());
        }

        @Test
        @DisplayName("Adding product with uninitialized fields (constructor bug) should still add")
        void addProductWithUninitializedFields() {
            Produto produto = new Produto("Notebook", 2500);
            // Constructor doesn't assign, so nome=null, preco=0.0
            carrinho.adcionarProduto(produto);
            assertEquals(1, carrinho.listarProdutos().size());
        }

        @Test
        @DisplayName("Adding multiple different products should increase cart size correctly")
        void addMultipleDifferentProducts() {
            for (int i = 0; i < 100; i++) {
                Produto p = new Produto("X", 10);
                p.setNome("Item" + i);
                p.setPreco(i * 10.0);
                carrinho.adcionarProduto(p);
            }
            assertEquals(100, carrinho.listarProdutos().size());
        }
    }

    // ========== removerProduto Tests ==========

    @Nested
    @DisplayName("removerProduto edge cases")
    class RemoverProdutoTests {

        @Test
        @DisplayName("Removing null product from empty cart should not throw exception")
        void removeNullFromEmptyCart() {
            assertDoesNotThrow(() -> carrinho.removerProduto(null));
        }

        @Test
        @DisplayName("Removing null product from non-empty cart should not throw exception")
        void removeNullFromNonEmptyCart() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            carrinho.adcionarProduto(produto);
            assertDoesNotThrow(() -> carrinho.removerProduto(null));
            assertEquals(1, carrinho.listarProdutos().size());
        }

        @Test
        @DisplayName("Removing product not in cart should not change cart")
        void removeProductNotInCart() {
            Produto p1 = new Produto("X", 10);
            p1.setNome("Mouse");
            carrinho.adcionarProduto(p1);

            Produto p2 = new Produto("Y", 20);
            p2.setNome("Teclado");
            carrinho.removerProduto(p2);

            assertEquals(1, carrinho.listarProdutos().size());
        }

        @Test
        @DisplayName("Removing product from empty cart should not throw exception")
        void removeFromEmptyCart() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            assertDoesNotThrow(() -> carrinho.removerProduto(produto));
        }

        @Test
        @DisplayName("Removing product that was added should reduce cart size")
        void removeExistingProduct() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            produto.setPreco(50.0);
            carrinho.adcionarProduto(produto);
            carrinho.removerProduto(produto);
            assertTrue(carrinho.listarProdutos().isEmpty());
        }

        @Test
        @DisplayName("Removing duplicate product should only remove one occurrence")
        void removeDuplicateProduct() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            produto.setPreco(50.0);
            carrinho.adcionarProduto(produto);
            carrinho.adcionarProduto(produto);
            carrinho.removerProduto(produto);
            assertEquals(1, carrinho.listarProdutos().size());
        }
    }

    // ========== listarProdutos Tests ==========

    @Nested
    @DisplayName("listarProdutos edge cases")
    class ListarProdutosTests {

        @Test
        @DisplayName("listarProdutos on empty cart should return empty list")
        void listarProdutosEmptyCart() {
            List<Produto> produtos = carrinho.listarProdutos();
            assertNotNull(produtos);
            assertTrue(produtos.isEmpty());
        }

        @Test
        @DisplayName("listarProdutos returns same reference (mutable list)")
        void listarProdutosReturnsMutableReference() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            carrinho.adcionarProduto(produto);

            List<Produto> list1 = carrinho.listarProdutos();
            List<Produto> list2 = carrinho.listarProdutos();
            assertSame(list1, list2);
        }

        @Test
        @DisplayName("External modification of listarProdutos result affects internal cart state")
        void listarProdutosExternalModification() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Mouse");
            carrinho.adcionarProduto(produto);

            List<Produto> produtos = carrinho.listarProdutos();
            produtos.clear();

            // Internal state was modified because listarProdutos returns direct reference
            assertTrue(carrinho.listarProdutos().isEmpty());
        }
    }

    // ========== calcularTotal Tests ==========

    @Nested
    @DisplayName("calcularTotal edge cases")
    class CalcularTotalTests {

        @Test
        @DisplayName("calcularTotal on empty cart should return 0.0")
        void calcularTotalEmptyCart() {
            assertEquals(0.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal with single product should return its price")
        void calcularTotalSingleProduct() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(250.0);
            carrinho.adcionarProduto(produto);
            assertEquals(250.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal with multiple products should return sum of prices")
        void calcularTotalMultipleProducts() {
            Produto p1 = new Produto("X", 10);
            p1.setPreco(100.0);
            Produto p2 = new Produto("Y", 20);
            p2.setPreco(200.0);
            Produto p3 = new Produto("Z", 30);
            p3.setPreco(300.0);

            carrinho.adcionarProduto(p1);
            carrinho.adcionarProduto(p2);
            carrinho.adcionarProduto(p3);

            assertEquals(600.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal with all zero-priced products should return 0.0")
        void calcularTotalAllZeroPriced() {
            Produto p1 = new Produto("X", 10);
            p1.setPreco(0.0);
            Produto p2 = new Produto("Y", 20);
            p2.setPreco(0.0);

            carrinho.adcionarProduto(p1);
            carrinho.adcionarProduto(p2);

            assertEquals(0.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal with uninitialized products (constructor bug) should return 0.0")
        void calcularTotalWithUninitializedProducts() {
            // Constructor doesn't assign preco, so it defaults to 0.0
            carrinho.adcionarProduto(new Produto("Notebook", 2500));
            carrinho.adcionarProduto(new Produto("Mouse", 100));
            assertEquals(0.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal with very large prices should return correct sum")
        void calcularTotalLargePrices() {
            Produto p1 = new Produto("X", 10);
            p1.setPreco(999999999.99);
            Produto p2 = new Produto("Y", 20);
            p2.setPreco(999999999.99);

            carrinho.adcionarProduto(p1);
            carrinho.adcionarProduto(p2);

            assertEquals(1999999999.98, carrinho.calcularTotal(), 0.01);
        }

        @Test
        @DisplayName("calcularTotal with very small prices should return correct sum")
        void calcularTotalSmallPrices() {
            Produto p1 = new Produto("X", 10);
            p1.setPreco(0.01);
            Produto p2 = new Produto("Y", 20);
            p2.setPreco(0.02);

            carrinho.adcionarProduto(p1);
            carrinho.adcionarProduto(p2);

            assertEquals(0.03, carrinho.calcularTotal(), 0.001);
        }

        @Test
        @DisplayName("calcularTotal after removing a product should update total")
        void calcularTotalAfterRemoval() {
            Produto p1 = new Produto("X", 10);
            p1.setPreco(100.0);
            Produto p2 = new Produto("Y", 20);
            p2.setPreco(200.0);

            carrinho.adcionarProduto(p1);
            carrinho.adcionarProduto(p2);
            carrinho.removerProduto(p1);

            assertEquals(200.0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("calcularTotal after applying discount to product in cart should reflect discounted price")
        void calcularTotalAfterDiscountApplied() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            carrinho.adcionarProduto(produto);

            produto.aplicarDesconto(10);  // 1000 -> 900

            assertEquals(900.0, carrinho.calcularTotal());
        }
    }
}

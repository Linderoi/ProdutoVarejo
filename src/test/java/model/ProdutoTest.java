package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    // ========== Constructor Tests ==========

    @Nested
    @DisplayName("Constructor edge cases")
    class ConstructorTests {

        @Test
        @DisplayName("Constructor does not assign fields - nome remains null and preco remains 0.0")
        void constructorDoesNotAssignFields() {
            Produto produto = new Produto("Notebook", 2500);
            // Note: The constructor body is empty, so fields are not assigned
            assertNull(produto.getNome());
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("Constructor with null name - nome remains null")
        void constructorWithNullName() {
            Produto produto = new Produto(null, 100);
            assertNull(produto.getNome());
        }

        @Test
        @DisplayName("Constructor with empty name - nome remains null (constructor is empty)")
        void constructorWithEmptyName() {
            Produto produto = new Produto("", 100);
            assertNull(produto.getNome());
        }

        @Test
        @DisplayName("Constructor with negative price - preco remains 0.0 (constructor is empty)")
        void constructorWithNegativePrice() {
            Produto produto = new Produto("Item", -50);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("Constructor with zero price - preco remains 0.0 (constructor is empty)")
        void constructorWithZeroPrice() {
            Produto produto = new Produto("Item", 0);
            assertEquals(0.0, produto.getPreco());
        }
    }

    // ========== setNome Tests ==========

    @Nested
    @DisplayName("setNome edge cases")
    class SetNomeTests {

        @Test
        @DisplayName("setNome with null should not change nome")
        void setNomeWithNull() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Valid");
            produto.setNome(null);
            assertEquals("Valid", produto.getNome());
        }

        @Test
        @DisplayName("setNome with empty string should not change nome")
        void setNomeWithEmptyString() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Valid");
            produto.setNome("");
            assertEquals("Valid", produto.getNome());
        }

        @Test
        @DisplayName("setNome with blank string (spaces only) should not change nome")
        void setNomeWithBlankString() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Valid");
            produto.setNome("   ");
            assertEquals("Valid", produto.getNome());
        }

        @Test
        @DisplayName("setNome with tab characters only should not change nome")
        void setNomeWithTabsOnly() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Valid");
            produto.setNome("\t\t");
            assertEquals("Valid", produto.getNome());
        }

        @Test
        @DisplayName("setNome with valid name should update nome")
        void setNomeWithValidName() {
            Produto produto = new Produto("X", 10);
            produto.setNome("Notebook");
            assertEquals("Notebook", produto.getNome());
        }

        @Test
        @DisplayName("setNome with single character should update nome")
        void setNomeWithSingleChar() {
            Produto produto = new Produto("X", 10);
            produto.setNome("A");
            assertEquals("A", produto.getNome());
        }

        @Test
        @DisplayName("setNome with very long string should update nome")
        void setNomeWithVeryLongString() {
            Produto produto = new Produto("X", 10);
            String longName = "A".repeat(10000);
            produto.setNome(longName);
            assertEquals(longName, produto.getNome());
        }

        @Test
        @DisplayName("setNome when nome is initially null should set nome")
        void setNomeWhenInitiallyNull() {
            Produto produto = new Produto("X", 10);
            // nome is null because constructor doesn't assign
            assertNull(produto.getNome());
            produto.setNome("NewName");
            assertEquals("NewName", produto.getNome());
        }
    }

    // ========== setPreco Tests ==========

    @Nested
    @DisplayName("setPreco edge cases")
    class SetPrecoTests {

        @Test
        @DisplayName("setPreco with negative value should not change preco")
        void setPrecoWithNegativeValue() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(100.0);
            produto.setPreco(-1.0);
            assertEquals(100.0, produto.getPreco());
        }

        @Test
        @DisplayName("setPreco with -0.01 should not change preco (boundary just below zero)")
        void setPrecoWithSmallNegative() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(50.0);
            produto.setPreco(-0.01);
            assertEquals(50.0, produto.getPreco());
        }

        @Test
        @DisplayName("setPreco with zero should update preco (boundary at zero)")
        void setPrecoWithZero() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(0.0);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("setPreco with very small positive value should update preco")
        void setPrecoWithSmallPositive() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(0.01);
            assertEquals(0.01, produto.getPreco(), 0.001);
        }

        @Test
        @DisplayName("setPreco with very large value should update preco")
        void setPrecoWithLargeValue() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(Double.MAX_VALUE);
            assertEquals(Double.MAX_VALUE, produto.getPreco());
        }

        @Test
        @DisplayName("setPreco with Double.MIN_VALUE (smallest positive) should update preco")
        void setPrecoWithMinPositiveValue() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(Double.MIN_VALUE);
            assertEquals(Double.MIN_VALUE, produto.getPreco());
        }

        @Test
        @DisplayName("setPreco with large negative should not change preco")
        void setPrecoWithLargeNegative() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(100.0);
            produto.setPreco(-Double.MAX_VALUE);
            assertEquals(100.0, produto.getPreco());
        }
    }

    // ========== aplicarDesconto Tests ==========

    @Nested
    @DisplayName("aplicarDesconto edge cases")
    class AplicarDescontoTests {

        @Test
        @DisplayName("aplicarDesconto with 0% should not change price (boundary - excluded)")
        void descontoZeroPercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(0);
            assertEquals(1000.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with negative percentage should not change price")
        void descontoNegativePercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(-10);
            assertEquals(1000.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with 100% should reduce price to zero (boundary - included)")
        void desconto100Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(100);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with 101% should not change price (boundary - above max)")
        void desconto101Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(101);
            assertEquals(1000.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with very small positive percentage should reduce price slightly")
        void descontoVerySmallPercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(0.001);
            assertEquals(999.99, produto.getPreco(), 0.01);
        }

        @Test
        @DisplayName("aplicarDesconto with 50% should halve the price")
        void desconto50Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(200.0);
            produto.aplicarDesconto(50);
            assertEquals(100.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with 1% boundary (just above min)")
        void desconto1Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(1);
            assertEquals(990.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with 99% boundary (just below max)")
        void desconto99Percent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(99);
            assertEquals(10.0, produto.getPreco(), 0.01);
        }

        @Test
        @DisplayName("aplicarDesconto applied multiple times should compound")
        void descontoMultipleTimes() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(10);  // 1000 -> 900
            produto.aplicarDesconto(10);  // 900 -> 810
            assertEquals(810.0, produto.getPreco(), 0.01);
        }

        @Test
        @DisplayName("aplicarDesconto on zero-priced product should remain zero")
        void descontoOnZeroPrice() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(0.0);
            produto.aplicarDesconto(50);
            assertEquals(0.0, produto.getPreco());
        }

        @Test
        @DisplayName("aplicarDesconto with very large valid percentage (99.999%)")
        void descontoLargeValidPercent() {
            Produto produto = new Produto("X", 10);
            produto.setPreco(1000.0);
            produto.aplicarDesconto(99.999);
            assertEquals(0.01, produto.getPreco(), 0.01);
        }
    }
}

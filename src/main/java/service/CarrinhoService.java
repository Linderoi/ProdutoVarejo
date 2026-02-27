package service;

import model.Produto;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoService {

    private List<Produto> produtos = new ArrayList<>();

    public void adcionarProduto(Produto produto){
        if (produto != null){
            produtos.add(produto);

        }
    }
    public void removerProduto(Produto produto){
        produtos.remove(produto);
    }
    public List<Produto> listarProdutos(){
        return produtos;
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto produto : produtos){
            total += produto.getPreco();
        }
        return total;
    }
}

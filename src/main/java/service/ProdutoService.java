package service;

import model.Produto;

public class ProdutoService {

    //Aplicar desconto ao produto
    public void aplicarDesconto(Produto produto, double percentual){
        if (produto != null){
            produto.aplicarDesconto(percentual);
        }
    }

    //Agora vamos por para exibir as indformações do produto
    public void exibirProduto(Produto produto){
        if (produto != null){
            System.out.println("Produto: " + produto.getNome());
            System.out.println("Preço: R$ " + produto.getPreco());
        }
    }
}

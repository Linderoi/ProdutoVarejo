package model;

public class Produto {

    private String nome;
    private double preco;

    //Construtor
    public Produto(String nome , double preco){

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }
    public void aplicarDesconto(double percentual){
        if (percentual > 0 && percentual <= 100){
            preco-= preco * (percentual / 100);
        }
    }

}

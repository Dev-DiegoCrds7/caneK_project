package caneK.factory;

public abstract class Caneca {
    protected String nome;
    protected double preco;

    public abstract void exibirDetalhes();

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

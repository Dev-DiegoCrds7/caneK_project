package caneK.factory;

public class CanecaTermica extends Caneca {
    public CanecaTermica() {
        this.nome = "Caneca Térmica";
        this.preco = 55.0;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

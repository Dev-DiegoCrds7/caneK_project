package caneK.factory;

public class CanecaSimples extends Caneca {
    public CanecaSimples() {
        this.nome = "Caneca Simples";
        this.preco = 25.0;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

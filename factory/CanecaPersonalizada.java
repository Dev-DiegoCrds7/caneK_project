package caneK.factory;

public class CanecaPersonalizada extends Caneca {
    public CanecaPersonalizada() {
        this.nome = "Caneca Personalizada";
        this.preco = 40.0;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

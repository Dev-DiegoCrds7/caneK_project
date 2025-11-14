package caneK.singleton;

import caneK.factory.Caneca;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private static CarrinhoDeCompras instancia;
    private List<Caneca> itens = new ArrayList<>();

    private CarrinhoDeCompras() {}

    public static CarrinhoDeCompras getInstancia() {
        if (instancia == null) {
            instancia = new CarrinhoDeCompras();
        }
        return instancia;
    }

    public void adicionarItem(Caneca caneca) {
        itens.add(caneca);
        System.out.println(caneca.getNome() + " adicionada ao carrinho.");
    }

    public void exibirItens() {
        System.out.println("\n--- Itens no Carrinho ---");
        for (Caneca c : itens) {
            c.exibirDetalhes();
        }
    }
}

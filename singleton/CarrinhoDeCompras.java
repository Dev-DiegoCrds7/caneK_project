package caneK.singleton;

import caneK.factory.Caneca;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton que representa o carrinho de compras da aplicação.
 *
 * Padrão Singleton: garante que exista apenas uma instância de
 * {@code CarrinhoDeCompras} durante a execução. Esta implementação usa
 * inicialização preguiçosa (lazy) e NÃO é thread-safe. Se a aplicação for
 * multi-threaded, considere sincronizar o acesso ou usar uma abordagem
 * thread-safe (ex.: enum singleton, inicialização estática ou sincronização).
 */
public class CarrinhoDeCompras {
    /** Instância única do singleton. */
    private static CarrinhoDeCompras instancia;

    /** Lista de itens (canecas) adicionadas ao carrinho. */
    private List<Caneca> itens = new ArrayList<>();

    /** Construtor privado impede criação externa. */
    private CarrinhoDeCompras() {}

    /**
     * Retorna a instância única do carrinho. Inicialização lazy.
     *
     * Nota: não thread-safe; duas threads simultâneas podem criar duas
     * instâncias em cenários de corrida.
     */
    public static CarrinhoDeCompras getInstancia() {
        if (instancia == null) {
            instancia = new CarrinhoDeCompras();
        }
        return instancia;
    }

    /**
     * Adiciona uma caneca ao carrinho e escreve uma mensagem simples no stdout.
     * @param caneca item a ser adicionado
     */
    public void adicionarItem(Caneca caneca) {
        itens.add(caneca);
        System.out.println(caneca.getNome() + " adicionada ao carrinho.");
    }

    /**
     * Exibe no console todos os itens atualmente no carrinho. Responsabilidade
     *: delegar a cada caneca a exibição de seus próprios detalhes.
     */
    public void exibirItens() {
        System.out.println("\n--- Itens no Carrinho ---");
        for (Caneca c : itens) {
            c.exibirDetalhes();
        }
    }
}

package caneK.factory;

/**
 * Produto concreto: Caneca simples.
 *
 * Representa a opção básica de caneca vendida pela aplicação. Possui preço
 * e nome definidos no construtor.
 */
public class CanecaSimples extends Caneca {
    /** Define valores padrão para a caneca simples. */
    public CanecaSimples() {
        this.nome = "Caneca Simples";
        this.preco = 25.0;
    }

    /** Mostra nome e preço da caneca simples. */
    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

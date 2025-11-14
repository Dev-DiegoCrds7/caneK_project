package caneK.factory;

/**
 * Produto concreto: Caneca térmica.
 *
 * Representa uma caneca com isolamento térmico (produto com preço mais alto).
 */
public class CanecaTermica extends Caneca {
    /** Inicializa nome e preço da caneca térmica. */
    public CanecaTermica() {
        this.nome = "Caneca Térmica";
        this.preco = 55.0;
    }

    /** Exibe informações da caneca térmica. */
    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

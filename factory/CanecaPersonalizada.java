package caneK.factory;

/**
 * Produto concreto: Caneca personalizada.
 *
 * Representa uma caneca que pode ser customizada (texto, imagem, cor) e
 * possui um preço próprio. Faz parte das variações criadas pela
 * {@link CanecaFactory}.
 */
public class CanecaPersonalizada extends Caneca {
    /** Construtor define valores padrão para nome e preço. */
    public CanecaPersonalizada() {
        this.nome = "Caneca Personalizada";
        this.preco = 40.0;
    }

    /** Exibe os detalhes desta caneca (nome e preço). */
    @Override
    public void exibirDetalhes() {
        System.out.println(nome + " - R$ " + preco);
    }
}

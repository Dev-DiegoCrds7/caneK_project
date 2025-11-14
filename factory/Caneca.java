package caneK.factory;

/**
 * Representa uma caneca genérica no sistema (produto do padrão Factory).
 *
 * Esta classe abstrata define a interface comum para todos os tipos de
 * canecas criadas pela fábrica (`CanecaFactory`). Cada subclasse deve
 * implementar o método {@link #exibirDetalhes()} para mostrar informações
 * específicas do tipo de caneca.
 *
 * Campos:
 * - nome: nome legível do produto
 * - preco: preço do produto
 *
 * Responsabilidade: definir comportamento/minimal contract compartilhado entre
 * as variações de caneca.
 */
public abstract class Caneca {
    /** Nome amigável da caneca (ex.: "Caneca Simples"). */
    protected String nome;

    /** Preço da caneca em reais. */
    protected double preco;

    /**
     * Exibe detalhes da caneca. Implementações concretas devem imprimir
     * informações relevantes (nome, preço e características específicas).
     */
    public abstract void exibirDetalhes();

    /** Retorna o nome da caneca. */
    public String getNome() {
        return nome;
    }

    /** Retorna o preço da caneca. */
    public double getPreco() {
        return preco;
    }
}

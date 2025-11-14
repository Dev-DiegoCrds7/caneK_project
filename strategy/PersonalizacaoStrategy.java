package caneK.strategy;

import caneK.factory.Caneca;

/**
 * Interface do padrão Strategy para personalização de canecas.
 *
 * Define o contrato que todas as estratégias de personalização devem
 * implementar. Cada implementação encapsula uma técnica distinta de
 * personalização (cor, texto, imagem, etc.).
 */
public interface PersonalizacaoStrategy {
    /**
     * Aplica a personalização na instância de {@link Caneca} fornecida.
     *
     * @param caneca objeto que receberá a personalização
     */
    void personalizar(Caneca caneca);
}

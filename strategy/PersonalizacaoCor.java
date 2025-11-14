package caneK.strategy;

import caneK.factory.Caneca;

/**
 * Estratégia concreta que aplica uma alteração de cor à caneca.
 *
 * Neste exemplo simples, o comportamento é apenas demonstrativo (imprime
 * uma mensagem). Em uma aplicação real, poderia alterar campos internos ou
 * acionar um serviço de renderização.
 */
public class PersonalizacaoCor implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        // Exemplo: aplicar cor à caneca (aqui apenas imprime uma mensagem)
        System.out.println("Alterando cor da " + caneca.getNome());
    }
}

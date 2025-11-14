package caneK.strategy;

import caneK.factory.Caneca;

/**
 * Estratégia concreta que aplica texto personalizado à caneca.
 *
 * Exemplo demonstrativo: imprime uma mensagem informando que o texto foi
 * aplicado. Em cenários reais, este método poderia armazenar o texto,
 * validar comprimento, fonte, alinhamento, etc.
 */
public class PersonalizacaoTexto implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        System.out.println("Aplicando texto personalizado na " + caneca.getNome());
    }
}

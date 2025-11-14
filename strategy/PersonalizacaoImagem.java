package caneK.strategy;

import caneK.factory.Caneca;

/**
 * Estratégia concreta que aplica uma imagem personalizada em uma caneca.
 *
 * Demonstração simples: imprime uma mensagem indicando a ação. Em uma
 * implementação real, aqui ocorreriam validações da imagem, redimensionamento
 * e armazenamento/associação ao produto.
 */
public class PersonalizacaoImagem implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        System.out.println("Aplicando imagem personalizada na " + caneca.getNome());
    }
}

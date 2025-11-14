package caneK.strategy;

import caneK.factory.Caneca;

public class PersonalizacaoImagem implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        System.out.println("Aplicando imagem personalizada na " + caneca.getNome());
    }
}

package caneK.strategy;

import caneK.factory.Caneca;

public class PersonalizacaoCor implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        System.out.println("Alterando cor da " + caneca.getNome());
    }
}

package caneK.strategy;

import caneK.factory.Caneca;

public class PersonalizacaoTexto implements PersonalizacaoStrategy {
    @Override
    public void personalizar(Caneca caneca) {
        System.out.println("Aplicando texto personalizado na " + caneca.getNome());
    }
}

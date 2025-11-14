package caneK.main;

import caneK.factory.*;
import caneK.strategy.*;
import caneK.singleton.*;

public class App {
    public static void main(String[] args) {
        // Criando canecas com o Factory Method
        Caneca caneca1 = CanecaFactory.criarCaneca("simples");
        Caneca caneca2 = CanecaFactory.criarCaneca("personalizada");

        // Aplicando estratégias de personalização
        PersonalizacaoStrategy texto = new PersonalizacaoTexto();
        texto.personalizar(caneca2);

        // Usando Singleton do carrinho
        CarrinhoDeCompras carrinho = CarrinhoDeCompras.getInstancia();
        carrinho.adicionarItem(caneca1);
        carrinho.adicionarItem(caneca2);

        // Exibindo resumo
        carrinho.exibirItens();
    }
}

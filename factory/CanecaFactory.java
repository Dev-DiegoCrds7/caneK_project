package caneK.factory;

/**
 * Fábrica simples para criação de objetos {@link Caneca} (padrão Factory).
 *
 * Uso: chama-se {@link #criarCaneca(String)} passando o tipo desejado e a
 * fábrica retorna uma instância concreta de {@link Caneca}.
 *
 * Tipos suportados atualmente: "simples", "personalizada", "termica".
 */
public class CanecaFactory {
    /**
     * Cria uma instância de {@link Caneca} de acordo com o tipo informado.
     *
     * @param tipo nome do tipo de caneca (case-insensitive)
     * @return instância concreta de Caneca
     * @throws IllegalArgumentException se o tipo não for reconhecido
     */
    public static Caneca criarCaneca(String tipo) {
        switch (tipo.toLowerCase()) {
            case "simples":
                // Retorna o produto concreto "CanecaSimples"
                return new CanecaSimples();
            case "personalizada":
                // Retorna o produto concreto "CanecaPersonalizada"
                return new CanecaPersonalizada();
            case "termica":
                // Retorna o produto concreto "CanecaTermica"
                return new CanecaTermica();
            default:
                // Tipo desconhecido -> informar o erro ao chamador
                throw new IllegalArgumentException("Tipo de caneca desconhecido: " + tipo);
        }
    }
}

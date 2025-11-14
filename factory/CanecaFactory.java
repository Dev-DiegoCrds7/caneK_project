package caneK.factory;

public class CanecaFactory {
    public static Caneca criarCaneca(String tipo) {
        switch (tipo.toLowerCase()) {
            case "simples":
                return new CanecaSimples();
            case "personalizada":
                return new CanecaPersonalizada();
            case "termica":
                return new CanecaTermica();
            default:
                throw new IllegalArgumentException("Tipo de caneca desconhecido: " + tipo);
        }
    }
}

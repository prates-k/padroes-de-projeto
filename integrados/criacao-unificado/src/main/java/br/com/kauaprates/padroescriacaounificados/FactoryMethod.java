package br.com.kauaprates.padroescriacaounificados;

public class FactoryMethod {
    public static FabricaAbstrata obterFabrica(String tipo) {
        if (tipo.equalsIgnoreCase("GRADUACAO")) {
            return FabricaGraduacao.getInstance();
        }
        else if (tipo.equalsIgnoreCase("POS")) {
            return FabricaPosGraduacao.getInstance();
        }
        throw new IllegalArgumentException("Tipo de fábrica desconhecido.");
    }
}

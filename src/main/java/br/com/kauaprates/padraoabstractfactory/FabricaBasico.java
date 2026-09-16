package br.com.kauaprates.padraoabstractfactory;

public class FabricaBasico implements FabricaAbstrata {
    @Override
    public PlanoTreino createPlanoTreino() {
        return new PlanoTreinoBasico();
    }

    @Override
    public AvaliacaoFisica createAvaliacaoFisica() {
        return new AvaliacaoFisicaBasica();
    }
}

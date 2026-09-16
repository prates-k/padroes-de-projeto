package br.com.kauaprates.padraoabstractfactory;

public class FabricaPremium implements FabricaAbstrata {
    @Override
    public PlanoTreino createPlanoTreino() {
        return new PlanoTreinoPremium();
    }

    @Override
    public AvaliacaoFisica createAvaliacaoFisica() {
        return new AvaliacaoFisicaPremium();
    }
}

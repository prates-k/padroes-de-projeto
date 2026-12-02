package br.com.kauaprates.padraoabstractfactory;

public class Cliente {
    private PlanoTreino planoTreino;
    private AvaliacaoFisica avaliacaoFisica;

    public Cliente (FabricaAbstrata fabrica) {
        this.planoTreino = fabrica.createPlanoTreino();
        this.avaliacaoFisica = fabrica.createAvaliacaoFisica();
    }

    public String emitirPlanoTreino() {
        return this.planoTreino.emitir();
    }

    public String emitirAvaliacaoFisica() {
        return this.avaliacaoFisica.emitir();
    }
}

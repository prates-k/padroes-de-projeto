package br.com.kauaprates.padroescriacaounificados;

public class Aluno {
    private String nome;
    private Historico historico;
    private Diploma diploma;

    public Aluno(String nome, String tipoEnsino) {
        this.nome = nome;

        FabricaAbstrata fabrica = FactoryMethod.obterFabrica(tipoEnsino);

        this.historico = fabrica.criarHistorico();
        this.diploma = fabrica.criarDiploma();
    }

    public void gerarDocumentos() {
        System.out.println("--- Documentos do Aluno: " + nome + " ---");
        historico.exibirHistorico();
        diploma.exibirDiploma();
        System.out.println();
    }
}

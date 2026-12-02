package br.com.kauaprates.padraobridge;

public class PersonalTrainer extends Funcionario {

    private int numSessoes;

    public PersonalTrainer(float salarioBase) {
        super(salarioBase);
    }

    public void setNumSessoes(int numSessoes) {
        this.numSessoes = numSessoes;
    }

    public float calcularSalario() {
        return this.salarioBase * this.numSessoes * (1 + this.certificacao.percentualAumento());
    }
}

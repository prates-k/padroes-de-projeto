package br.com.kauaprates.padraobridge;

public class Instrutor extends Funcionario {

    public Instrutor(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase * (1 + this.certificacao.percentualAumento());
    }
}

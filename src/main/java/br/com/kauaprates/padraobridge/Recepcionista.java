package br.com.kauaprates.padraobridge;

public class Recepcionista extends Funcionario {

    public Recepcionista(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase;
    }
}

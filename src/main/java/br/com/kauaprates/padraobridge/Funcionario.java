package br.com.kauaprates.padraobridge;

public abstract class Funcionario {

    protected Certificacao certificacao;

    protected float salarioBase;

    public Funcionario(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setCertificacao(Certificacao certificacao) {
        this.certificacao = certificacao;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract float calcularSalario();
}

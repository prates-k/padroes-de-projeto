package br.com.kauaprates.padraobridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonalTrainerTest {

    @Test
    void deveRetornarSalarioPersonalTrainerComCertificacaoBasica() {
        Certificacao certificacao = new CertificacaoBasica();
        PersonalTrainer personalTrainer = new PersonalTrainer(50.0f);
        personalTrainer.setCertificacao(certificacao);
        personalTrainer.setNumSessoes(2);
        assertEquals(100.0f, personalTrainer.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPersonalTrainerComCertificacaoIntermediaria() {
        Certificacao certificacao = new CertificacaoIntermediaria();
        PersonalTrainer personalTrainer = new PersonalTrainer(50.0f);
        personalTrainer.setCertificacao(certificacao);
        personalTrainer.setNumSessoes(2);
        assertEquals(110.0f, personalTrainer.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPersonalTrainerComCertificacaoAvancada() {
        Certificacao certificacao = new CertificacaoAvancada();
        PersonalTrainer personalTrainer = new PersonalTrainer(50.0f);
        personalTrainer.setCertificacao(certificacao);
        personalTrainer.setNumSessoes(2);
        assertEquals(120.0f, personalTrainer.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPersonalTrainerComCertificacaoEspecialista() {
        Certificacao certificacao = new CertificacaoEspecialista();
        PersonalTrainer personalTrainer = new PersonalTrainer(50.0f);
        personalTrainer.setCertificacao(certificacao);
        personalTrainer.setNumSessoes(2);
        assertEquals(130.0f, personalTrainer.calcularSalario(), 0.01f);
    }
}

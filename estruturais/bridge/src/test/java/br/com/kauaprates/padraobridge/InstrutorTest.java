package br.com.kauaprates.padraobridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InstrutorTest {

    @Test
    void deveRetornarSalarioInstrutorComCertificacaoBasica() {
        Certificacao certificacao = new CertificacaoBasica();
        Instrutor instrutor = new Instrutor(2000.0f);
        instrutor.setCertificacao(certificacao);
        assertEquals(2000.0f, instrutor.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioInstrutorComCertificacaoIntermediaria() {
        Certificacao certificacao = new CertificacaoIntermediaria();
        Instrutor instrutor = new Instrutor(2000.0f);
        instrutor.setCertificacao(certificacao);
        assertEquals(2200.0f, instrutor.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioInstrutorComCertificacaoAvancada() {
        Certificacao certificacao = new CertificacaoAvancada();
        Instrutor instrutor = new Instrutor(2000.0f);
        instrutor.setCertificacao(certificacao);
        assertEquals(2400.0f, instrutor.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioInstrutorComCertificacaoEspecialista() {
        Certificacao certificacao = new CertificacaoEspecialista();
        Instrutor instrutor = new Instrutor(2000.0f);
        instrutor.setCertificacao(certificacao);
        assertEquals(2600.0f, instrutor.calcularSalario(), 0.01f);
    }
}

package br.com.kauaprates.padraobridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecepcionistaTest {

    @Test
    void deveRetornarSalarioRecepcionistaComCertificacaoBasica() {
        Certificacao certificacao = new CertificacaoBasica();
        Recepcionista recepcionista = new Recepcionista(1000.0f);
        recepcionista.setCertificacao(certificacao);
        assertEquals(1000.0f, recepcionista.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioRecepcionistaComCertificacaoIntermediaria() {
        Certificacao certificacao = new CertificacaoIntermediaria();
        Recepcionista recepcionista = new Recepcionista(1000.0f);
        recepcionista.setCertificacao(certificacao);
        assertEquals(1000.0f, recepcionista.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioRecepcionistaComCertificacaoAvancada() {
        Certificacao certificacao = new CertificacaoAvancada();
        Recepcionista recepcionista = new Recepcionista(1000.0f);
        recepcionista.setCertificacao(certificacao);
        assertEquals(1000.0f, recepcionista.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioRecepcionistaComCertificacaoEspecialista() {
        Certificacao certificacao = new CertificacaoEspecialista();
        Recepcionista recepcionista = new Recepcionista(1000.0f);
        recepcionista.setCertificacao(certificacao);
        assertEquals(1000.0f, recepcionista.calcularSalario(), 0.01f);
    }
}

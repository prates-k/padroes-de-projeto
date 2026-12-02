package br.com.kauaprates.padraoabstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    @Test
    void deveEmitirAvaliacaoFisicaBasica() {
        FabricaAbstrata fabrica = new FabricaBasico();
        Cliente cliente = new Cliente(fabrica);
        assertEquals("Avaliação Física Básica", cliente.emitirAvaliacaoFisica());
    }

    @Test
    void deveEmitirAvaliacaoFisicaPremium() {
        FabricaAbstrata fabrica = new FabricaPremium();
        Cliente cliente = new Cliente(fabrica);
        assertEquals("Avaliação Física Premium", cliente.emitirAvaliacaoFisica());
    }

    @Test
    void deveEmitirPlanoTreinoBasico() {
        FabricaAbstrata fabrica = new FabricaBasico();
        Cliente cliente = new Cliente(fabrica);
        assertEquals("Plano de Treino Básico", cliente.emitirPlanoTreino());
    }

    @Test
    void deveEmitirPlanoTreinoPremium() {
        FabricaAbstrata fabrica = new FabricaPremium();
        Cliente cliente = new Cliente(fabrica);
        assertEquals("Plano de Treino Premium", cliente.emitirPlanoTreino());
    }
}

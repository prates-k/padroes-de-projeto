package br.com.kauaprates.padroescriacaounificados;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SistemaAcademicoTest {

//single

    @Test
    public void deveGarantirMesmaInstanciaParaFabricaGraduacao() {
        FabricaGraduacao fabrica1 = FabricaGraduacao.getInstance();
        FabricaGraduacao fabrica2 = FabricaGraduacao.getInstance();

        assertNotNull(fabrica1);
        assertSame(fabrica1, fabrica2, "A fábrica de graduação deve ser uma instância única (Singleton).");
    }

    @Test
    public void deveGarantirMesmaInstanciaParaFabricaPosGraduacao() {
        FabricaPosGraduacao fabrica1 = FabricaPosGraduacao.getInstance();
        FabricaPosGraduacao fabrica2 = FabricaPosGraduacao.getInstance();

        assertNotNull(fabrica1);
        assertSame(fabrica1, fabrica2, "A fábrica de pós-graduação deve ser uma instância única (Singleton).");
    }


// fac

    @Test
    public void deveRetornarFabricaGraduacaoPeloFactoryMethod() {
        FabricaAbstrata fabrica = FactoryMethod.obterFabrica("GRADUACAO");
        assertTrue(fabrica instanceof FabricaGraduacao);
    }

    @Test
    public void deveRetornarFabricaPosGraduacaoPeloFactoryMethod() {
        FabricaAbstrata fabrica = FactoryMethod.obterFabrica("POS");
        assertTrue(fabrica instanceof FabricaPosGraduacao);
    }

    @Test
    public void deveLancarExcecaoParaTipoDeFabricaInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            FactoryMethod.obterFabrica("TIPO_INEXISTENTE");
        });
    }


//Abs

    @Test
    public void deveCriarHistoricoEDiplomaDeGraduacaoCorretamente() {
        FabricaAbstrata fabrica = FabricaGraduacao.getInstance();

        Historico historico = fabrica.criarHistorico();
        Diploma diploma = fabrica.criarDiploma();

        assertTrue(historico instanceof HistoricoGraduacao, "O histórico criado deve ser de Graduação.");
        assertTrue(diploma instanceof DiplomaGraduacao, "O diploma criado deve ser de Graduação.");
        assertNotNull(historico);
        assertNotNull(diploma);
    }



    @Test
    public void deveCriarHistoricoEDiplomaDePosGraduacaoCorretamente() {
        FabricaAbstrata fabrica = FabricaPosGraduacao.getInstance();

        Historico historico = fabrica.criarHistorico();
        Diploma diploma = fabrica.criarDiploma();

        assertTrue(historico instanceof HistoricoPosGraduacao, "O histórico criado deve ser de Pós-Graduação.");
        assertTrue(diploma instanceof DiplomaPosGraduacao, "O diploma criado deve ser de Pós-Graduação.");
        assertNotNull(historico);
        assertNotNull(diploma);
    }
}

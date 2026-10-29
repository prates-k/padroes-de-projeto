package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {

    @Test
    void deveElogiarRecepcao() {
        Aluno aluno = new Aluno();
        assertEquals("A Ouvidoria agradece seu contato.\nA Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Recepção agradece a mensagem: Ótimo atendimento",
                aluno.elogiarRecepcao("Ótimo atendimento"));
    }

    @Test
    void deveReclamarRecepcao() {
        Aluno aluno = new Aluno();
        assertEquals("A Ouvidoria agradece seu contato.\nA Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Recepção vai procurar melhorar o serviço da reclamação: Lentidão no atendimento",
                aluno.reclamarRecepcao("Lentidão no atendimento"));
    }

    @Test
    void deveSugerirRecepcao() {
        Aluno aluno = new Aluno();
        assertEquals("A Ouvidoria agradece seu contato.\nA Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Recepção vai analisar a sugestão: Ampliar horário funcionamento",
                aluno.sugerirRecepcao("Ampliar horário funcionamento"));
    }

}
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoMusculacaoTest {

    @Test
    void deveRetonarAprovado() {
        AlunoMusculacao aluno = new AlunoMusculacao();
        aluno.setNota1(6.0f);
        aluno.setNota2(6.0f);
        assertEquals("Aprovado", aluno.verificarAprovacao());
    }

    @Test
    void deveRetonarReprovado() {
        AlunoMusculacao aluno = new AlunoMusculacao();
        aluno.setNota1(6.0f);
        aluno.setNota2(5.9f);
        assertEquals("Reprovado", aluno.verificarAprovacao());
    }

    @Test
    void deveRetornarInformacoes() {
        AlunoMusculacao aluno = new AlunoMusculacao();
        aluno.setNota1(6.0f);
        aluno.setNota2(5.9f);
        aluno.setNome("Marcelo");
        aluno.setMatricula(2);
        assertEquals("Aluno{matricula=2, nome='Marcelo', resultado=Reprovado}", aluno.getInfo());
    }
}
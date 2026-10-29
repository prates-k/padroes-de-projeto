package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoCrossfitTest {

    @Test
    void deveRetonarAprovado() {
        AlunoCrossfit aluno = new AlunoCrossfit();
        aluno.setNota1(7.0f);
        aluno.setNota2(7.0f);
        assertEquals("Aprovado", aluno.verificarAprovacao());
    }

    @Test
    void deveRetonarReprovado() {
        AlunoCrossfit aluno = new AlunoCrossfit();
        aluno.setNota1(7.0f);
        aluno.setNota2(6.9f);
        assertEquals("Reprovado", aluno.verificarAprovacao());
    }

    @Test
    void deveRetornarInformacoes() {
        AlunoCrossfit aluno = new AlunoCrossfit();
        aluno.setNota1(7.0f);
        aluno.setNota2(7.0f);
        aluno.setNome("Marco");
        aluno.setMatricula(1);
        assertEquals("AlunoCrossfit{matricula=1, nome='Marco', resultado=Aprovado}", aluno.getInfo());
    }
}
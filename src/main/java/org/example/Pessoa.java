package org.example;

public class Pessoa {

    public String elogiarRecepcao(String mensagem) {
        return Ouvidoria.getInstancia().receberElogioRecepcao(mensagem);
    }

    public String reclamarRecepcao(String mensagem) {
        return Ouvidoria.getInstancia().receberReclamacaoRecepcao(mensagem);
    }

    public String sugerirRecepcao(String mensagem) {
        return Ouvidoria.getInstancia().receberSugestaoRecepcao(mensagem);
    }

}

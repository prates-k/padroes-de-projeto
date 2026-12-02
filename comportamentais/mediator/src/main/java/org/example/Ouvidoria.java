package org.example;

public class Ouvidoria {

    private static Ouvidoria instancia = new Ouvidoria();

    private Ouvidoria() {}

    public static Ouvidoria getInstancia() {
        return instancia;
    }

    public String receberElogioRecepcao(String mensagem) {
        return "A Ouvidoria agradece seu contato.\n"+
                "A Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Recepcao.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoRecepcao(String mensagem) {
        return "A Ouvidoria agradece seu contato.\n"+
                "A Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Recepcao.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoRecepcao(String mensagem) {
        return "A Ouvidoria agradece seu contato.\n"+
                "A Recepção respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Recepcao.getInstancia().receberSugestao(mensagem);
    }

}

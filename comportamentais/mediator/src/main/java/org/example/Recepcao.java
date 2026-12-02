package org.example;

public class Recepcao implements Setor {

    private static Recepcao instancia = new Recepcao();

    private Recepcao() {}

    public static Recepcao getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "A Recepção vai procurar melhorar o serviço da reclamação: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "A Recepção agradece a mensagem: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "A Recepção vai analisar a sugestão: " + mensagem;
    }
}

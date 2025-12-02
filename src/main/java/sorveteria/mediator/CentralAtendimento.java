package sorveteria.mediator;

public class CentralAtendimento {

    private static CentralAtendimento instancia = new CentralAtendimento();

    private CentralAtendimento() {}

    public static CentralAtendimento getInstancia() {
        return instancia;
    }

    public String receberElogioCozinha(String mensagem) {
        return "A Central agradece seu contato.\n"+
                "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Cozinha.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoCozinha(String mensagem) {
        return "A Central agradece seu contato.\n"+
                "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Cozinha.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoCozinha(String mensagem) {
        return "A Central agradece seu contato.\n"+
                "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Cozinha.getInstancia().receberSugestao(mensagem);
    }
}
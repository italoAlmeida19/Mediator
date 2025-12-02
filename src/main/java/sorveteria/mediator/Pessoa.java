package sorveteria.mediator;

public class Pessoa {

    public String elogiarCozinha(String mensagem) {
        return CentralAtendimento.getInstancia().receberElogioCozinha(mensagem);
    }

    public String reclamarCozinha(String mensagem) {
        return CentralAtendimento.getInstancia().receberReclamacaoCozinha(mensagem);
    }

    public String sugerirCozinha(String mensagem) {
        return CentralAtendimento.getInstancia().receberSugestaoCozinha(mensagem);
    }
}
package sorveteria.mediator;

public class Cozinha implements Departamento {

    private static Cozinha instancia = new Cozinha();

    private Cozinha() {}

    public static Cozinha getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "A Cozinha vai verificar o ocorrido com o pedido: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "A Cozinha agradece o elogio ao sorvete: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "A Cozinha vai analisar a sugestão de novo sabor: " + mensagem;
    }
}
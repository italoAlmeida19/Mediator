package sorveteria.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClienteTest {

    @Test
    void deveElogiarCozinha() {
        Cliente cliente = new Cliente();
        assertEquals("A Central agradece seu contato.\n" +
                        "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Cozinha agradece o elogio ao sorvete: Muito cremoso",
                cliente.elogiarCozinha("Muito cremoso"));
    }

    @Test
    void deveReclamarCozinha() {
        Cliente cliente = new Cliente();
        assertEquals("A Central agradece seu contato.\n" +
                        "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Cozinha vai verificar o ocorrido com o pedido: Sorvete veio derretido",
                cliente.reclamarCozinha("Sorvete veio derretido"));
    }

    @Test
    void deveSugerirCozinha() {
        Cliente cliente = new Cliente();
        assertEquals("A Central agradece seu contato.\n" +
                        "A Cozinha respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>A Cozinha vai analisar a sugestão de novo sabor: Pistache com Chocolate Branco",
                cliente.sugerirCozinha("Pistache com Chocolate Branco"));
    }
}
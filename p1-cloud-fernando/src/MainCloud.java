/**
 * CAMPO DE TESTES - NexusCloud Manager.
 *
 * Executa o roteiro exato de 10 passos pedido na avaliação, sem deixar
 * a aplicação sofrer "crash" (exceto no passo 6, que é um crash proposital
 * para PROVAR que a regra Unchecked funciona).
 */
public class MainCloud {

    // "throws Exception" permite que o PASSO 6 (abaixo) seja descomentado e
    // estoure a exceção UNCHECKED direto no console, SEM try-catch, e ainda
    // assim o projeto compila (pois alocarContainer também declara uma
    // exceção CHECKED, que sem isto exigiria try-catch obrigatório).
    public static void main(String[] args) throws Exception {

        // PASSO 1: Instancia o CloudManager.
        CloudManager manager = new CloudManager();

        // PASSO 2: Instancia 1 Cliente.
        Cliente cliente = new Cliente("111.222.333-44", "Wayne Enterprises");

        // PASSO 3: Instancia 1 Servidor (IP, RAM Total 16.0 GB, Preço R$ 5.50).
        Servidor servidor = new Servidor("192.168.0.1", 16.0, 5.50);

        // PASSO 4: Registra o cliente no banco e adiciona o servidor a ele.
        manager.registrarCliente(cliente);
        manager.provisionarServidor(cliente, servidor);

        // PASSO 5: Instancia 2 Containers diferentes.
        Container container1 = new Container("C-01", "API Gateway", 10.0);
        Container container2 = new Container("C-02", "Banco de Dados", 8.0);

        // =====================================================================
        // PASSO 6: Teste de Falha UNCHECKED (ServidorOfflineException).
        // O servidor nasce DESLIGADO, então esta linha estoura a exceção
        // propositalmente (mensagem vermelha no console), SEM try-catch.
        //
        // >>> Para ver a regra funcionando: DESCOMENTE a linha abaixo, rode,
        //     observe o erro vermelho, e depois COMENTE-A de novo para seguir.
        // =====================================================================
        // servidor.alocarContainer(container1);

        // PASSO 7: Liga o servidor.
        servidor.ligar();

        // PASSO 8: Alocação com sucesso (agora o servidor está ligado).
        //          Container 1 usa 10.0 GB -> cabe nos 16.0 GB.
        try {
            servidor.alocarContainer(container1);
            System.out.println("✅ Container 1 alocado com sucesso: " + container1.getNomeApp());
        } catch (CapacidadeExcedidaException e) {
            // Não deve cair aqui no passo 8, mas o compilador exige o tratamento
            // da exceção checked.
            System.out.println("⚠️ " + e.getMessage());
        }

        // PASSO 9: Teste de Falha CHECKED (CapacidadeExcedidaException).
        //          10.0 (em uso) + 8.0 (container 2) = 18.0 > 16.0 -> estoura.
        //          Capturamos de forma elegante, sem derrubar o programa.
        try {
            servidor.alocarContainer(container2);
            System.out.println("✅ Container 2 alocado com sucesso: " + container2.getNomeApp());
        } catch (CapacidadeExcedidaException e) {
            System.out.println("🛡️ Exceção capturada com elegância -> " + e.getMessage());
        }

        // PASSO 10: Imprime a fatura ativa do cliente. Deve ser 5.50
        //           (1 servidor ligado, preço R$ 5.50/h).
        double fatura = manager.calcularFaturaAtiva(cliente);
        System.out.println("💰 Fatura ativa do cliente " + cliente.getNome()
                + ": R$ " + fatura);
    }
}

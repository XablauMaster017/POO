public class MainCloud {
    public static void main(String[] args) throws Exception {
        CloudManager manager = new CloudManager();

        Cliente cliente = new Cliente("111.222.333-44", "Wayne Enterprises");

        Servidor servidor = new Servidor("192.168.0.1", 16.0, 5.50);

        manager.registrarCliente(cliente);
        manager.provisionarServidor(cliente, servidor);

        Container container1 = new Container("C-01", "API Gateway", 10.0);
        Container container2 = new Container("C-02", "Banco de Dados", 8.0);

        // servidor.alocarContainer(container1);

        servidor.ligar();

        try {
            servidor.alocarContainer(container1);
            System.out.println("Container 1 alocado com sucesso: " + container1.getNomeApp());
        } catch (CapacidadeExcedidaException e) {
            System.out.println(e.getMessage());
        }

        try {
            servidor.alocarContainer(container2);
            System.out.println("Container 2 alocado com sucesso: " + container2.getNomeApp());
        } catch (CapacidadeExcedidaException e) {
            System.out.println("Exceção capturada com elegância -> " + e.getMessage());
        }

        double fatura = manager.calcularFaturaAtiva(cliente);
        System.out.println("Fatura ativa do cliente " + cliente.getNome()
                + ": R$ " + fatura);
    }
}

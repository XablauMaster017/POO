import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * RN02 / RN04 - Banco de dados principal da NexusCloud.
 *
 * - RN02: bancoDeDados é um Map de alta performance (HashMap).
 *   Chave  = Cliente (usa equals/hashCode por CPF).
 *   Valor  = Set<Servidor> (sem duplicação, sem ordem) -> HashSet.
 * - RN04: calcularFaturaAtiva usa Streams, sem laços imperativos.
 */
public class CloudManager {

    // RN02: implementação baseada em Hash, inicializada na declaração.
    private Map<Cliente, Set<Servidor>> bancoDeDados = new HashMap<>();

    /**
     * Registra um cliente no banco, criando seu conjunto (vazio) de servidores.
     */
    public void registrarCliente(Cliente c) {
        bancoDeDados.put(c, new HashSet<>());
    }

    /**
     * Provisiona (associa) um servidor a um cliente já registrado.
     * Usa getOrDefault para não quebrar caso o cliente ainda não exista.
     */
    public void provisionarServidor(Cliente c, Servidor s) {
        bancoDeDados.computeIfAbsent(c, chave -> new HashSet<>()).add(s);
    }

    /**
     * RN04 - Streams API (SEM for/while/if).
     * Acessa o conjunto de servidores do cliente, filtra apenas os LIGADOS,
     * extrai o precoPorHora e soma o total.
     */
    public double calcularFaturaAtiva(Cliente c) {
        return bancoDeDados.getOrDefault(c, new HashSet<>())
                .stream()
                .filter(Servidor::isStatusLigado)
                .mapToDouble(Servidor::getPrecoPorHora)
                .sum();
    }

    public Map<Cliente, Set<Servidor>> getBancoDeDados() {
        return bancoDeDados;
    }
}

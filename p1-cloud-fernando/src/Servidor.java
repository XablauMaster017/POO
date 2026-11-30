import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * RN01 / RN02 / RN03 / RN04 - Servidor virtual da NexusCloud.
 *
 * - Identidade (RN01): dois Servidores são iguais se possuem o mesmo IP.
 * - Associação (RN02): mantém uma lista cronológica de containers,
 *   inicializada na declaração para evitar NullPointerException.
 * - Resiliência (RN03): alocarContainer aplica política Fail-Fast.
 * - Streams (RN04): calcularRamEmUso soma a RAM sem laços imperativos.
 */
public class Servidor {

    private String ip;
    private double precoPorHora;
    private double ramTotal;
    private boolean statusLigado;

    // RN02: inicializado na declaração -> nunca é null.
    private List<Container> containers = new ArrayList<>();

    public Servidor(String ip, double ramTotal, double precoPorHora) {
        this.ip = ip;
        this.ramTotal = ramTotal;
        this.precoPorHora = precoPorHora;
        this.statusLigado = false; // RN: o servidor nasce desligado.
    }

    public void ligar() {
        this.statusLigado = true;
    }

    public void desligar() {
        this.statusLigado = false;
    }

    /**
     * RN03 - Motor de Alocação com política Fail-Fast.
     *
     * 1. Se o servidor estiver desligado -> ServidorOfflineException (unchecked).
     * 2. Se a RAM em uso + a RAM do novo container ultrapassar a RAM total
     *    -> CapacidadeExcedidaException (checked).
     * Só depois de passar nas duas barreiras o container é adicionado.
     */
    public void alocarContainer(Container c) throws CapacidadeExcedidaException {
        if (!statusLigado) {
            throw new ServidorOfflineException(
                    "Erro: Não é possível alocar containers em um servidor desligado.");
        }

        if (calcularRamEmUso() + c.getRamNecessaria() > ramTotal) {
            throw new CapacidadeExcedidaException(
                    "Falha Crítica: Memória RAM insuficiente no servidor " + ip + ".");
        }

        containers.add(c);
    }

    /**
     * RN04 - Streams API (SEM for/while).
     * Extrai (mapToDouble) a ramNecessaria de cada container e soma (sum).
     */
    public double calcularRamEmUso() {
        return containers.stream()
                .mapToDouble(Container::getRamNecessaria)
                .sum();
    }

    public String getIp() {
        return ip;
    }

    public double getPrecoPorHora() {
        return precoPorHora;
    }

    public double getRamTotal() {
        return ramTotal;
    }

    public boolean isStatusLigado() {
        return statusLigado;
    }

    public List<Container> getContainers() {
        return containers;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setPrecoPorHora(double precoPorHora) {
        this.precoPorHora = precoPorHora;
    }

    public void setRamTotal(double ramTotal) {
        this.ramTotal = ramTotal;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Servidor outro = (Servidor) obj;
        return Objects.equals(ip, outro.ip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ip);
    }

    @Override
    public String toString() {
        return "Servidor{ip='" + ip + "', ligado=" + statusLigado
                + ", ramTotal=" + ramTotal + "GB, ramEmUso=" + calcularRamEmUso()
                + "GB, preco=R$" + precoPorHora + "/h}";
    }
}

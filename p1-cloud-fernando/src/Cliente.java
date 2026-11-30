import java.util.Objects;

/**
 * RN01 - Domínio e Identidade Absoluta.
 *
 * Representa um cliente da NexusCloud.
 * Regra de Identidade: dois Clientes são iguais se possuem o mesmo CPF.
 */
public class Cliente {

    private String cpf;
    private String nome;

    public Cliente(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Identidade lógica de negócio: o CPF é o que distingue um cliente,
     * não o endereço de memória. Essencial para usar Cliente como CHAVE do Map.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente outro = (Cliente) obj;
        return Objects.equals(cpf, outro.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        return "Cliente{nome='" + nome + "', cpf='" + cpf + "'}";
    }
}

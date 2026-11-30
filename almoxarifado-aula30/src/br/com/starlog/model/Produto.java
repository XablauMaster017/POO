package br.com.starlog.model;

/**
 * Entidade de Domínio (POJO) do Almoxarifado StarLog.
 *
 * Controle de invariantes via Fail-Fast no construtor:
 *  - nome: não nulo e com ao menos 3 caracteres;
 *  - preco: estritamente positivo (> 0);
 *  - estoque: não negativo (>= 0).
 * As validações são reaproveitadas pelos setters de preço e estoque.
 */
public class Produto {

    private Long id;
    private String nome;
    private double preco;
    private int estoque;

    /** Construtor de persistência (com id) - hidrata tuplas do banco. */
    public Produto(Long id, String nome, double preco, int estoque) {
        validarNome(nome);
        validarPreco(preco);
        validarEstoque(estoque);
        this.id = id;
        this.nome = nome.trim();
        this.preco = preco;
        this.estoque = estoque;
    }

    /** Construtor de negócio (sem id) - id será gerado pelo banco. */
    public Produto(String nome, double preco, int estoque) {
        this(null, nome, preco, estoque);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome deve ter ao menos 3 caracteres.");
        }
    }

    private void validarPreco(double preco) {
        if (preco <= 0.0) {
            throw new IllegalArgumentException("O preço deve ser estritamente positivo.");
        }
    }

    private void validarEstoque(int estoque) {
        if (estoque < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        validarPreco(preco);
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        validarEstoque(estoque);
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-25s | R$ %8.2f | Estoque: %3d un",
                id != null ? id : 0, nome, preco, estoque);
    }
}

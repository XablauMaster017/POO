package br.com.bookstore.model;

/**
 * Entidade de Domínio (POJO) do catálogo BookStore.
 *
 * Blindagem de invariantes: o construtor valida os dados e dispara
 * IllegalArgumentException (Fail-Fast) se o objeto nascer inválido.
 */
public class Livro {

    private Long id;
    private String titulo;
    private String autor;
    private double preco;

    /**
     * Construtor COMPLETO - usado para hidratar tuplas vindas do banco (com id).
     */
    public Livro(Long id, String titulo, String autor, double preco) {
        validar(titulo, autor, preco);
        this.id = id;
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.preco = preco;
    }

    /**
     * Construtor de NEGÓCIO - usado ao criar um livro novo (id ainda nulo,
     * será gerado pelo banco no INSERT).
     */
    public Livro(String titulo, String autor, double preco) {
        this(null, titulo, autor, preco);
    }

    /**
     * Regras de invariância do domínio.
     */
    private void validar(String titulo, String autor, double preco) {
        if (titulo == null || titulo.trim().length() < 2) {
            throw new IllegalArgumentException("O título deve ter ao menos 2 caracteres.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor não pode ser nulo ou vazio.");
        }
        if (preco <= 0.0) {
            throw new IllegalArgumentException("O preço de venda deve ser estritamente positivo.");
        }
    }

    public Long getId() {
        return id;
    }

    /** Único setter permitido: sincroniza a PK gerada pelo banco. */
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-30s | %-22s | R$ %7.2f",
                id != null ? id : 0, titulo, autor, preco);
    }
}

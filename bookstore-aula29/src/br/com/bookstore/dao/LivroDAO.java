package br.com.bookstore.dao;

import br.com.bookstore.model.Livro;
import java.util.List;
import java.util.Optional;

/**
 * Contrato (interface) de persistência de Livro.
 *
 * A camada de negócio depende desta interface pura, não de JDBC (DIP - SOLID).
 * Assim é possível trocar SQLite por PostgreSQL ou por um Mock em memória
 * sem alterar o Controller/Main.
 */
public interface LivroDAO {

    void salvar(Livro livro);

    Optional<Livro> buscarPorId(Long id);

    List<Livro> listarTodos();
}

package br.com.starlog.dao;

import br.com.starlog.model.Produto;
import java.util.List;
import java.util.Optional;

/**
 * Contrato (interface) de persistência de Produto - CRUD completo.
 *
 * A camada de negócio depende desta interface pura (DIP - SOLID),
 * sem conhecer detalhes de JDBC/SQLite.
 */
public interface ProdutoDAO {

    void salvar(Produto produto);

    Optional<Produto> buscarPorId(Long id);

    List<Produto> listarTodos();

    boolean atualizar(Produto produto);

    boolean excluir(Long id);
}

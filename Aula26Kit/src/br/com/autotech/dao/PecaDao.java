package br.com.autotech.dao;

import br.com.autotech.factory.ConexaoFactory;
import br.com.autotech.model.Peca;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PECADAO (AUTOTECH) • PERSISTÊNCIA LOCAL EM SQLITE
 * ============================================================================
 * Implementa o CRUD da tabela "pecas" no arquivo autotech.db.
 * Todo acesso ao banco usa try-with-resources para fechar Connection,
 * PreparedStatement e ResultSet automaticamente (evita "database is locked").
 * ============================================================================
 */
public class PecaDao {

    /**
     * MISSÃO 1: DDL AUTOMÁTICO
     * Cria a tabela "pecas" no SQLite se ela ainda não existir.
     */
    public void criarTabelaSeNaoExistir() {
        String sql = """
            CREATE TABLE IF NOT EXISTS pecas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                codigo TEXT UNIQUE NOT NULL,
                nome TEXT NOT NULL,
                preco REAL NOT NULL,
                estoque INTEGER NOT NULL
            );
        """;

        try (Connection conn = ConexaoFactory.obterConexao();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("🔧 [AutoTech] Tabela 'pecas' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro na Missão 1 (criarTabela): " + e.getMessage());
        }
    }

    /**
     * MISSÃO 2: INSERT COM RESGATE DE CHAVE PRIMÁRIA
     * Salva a peça e preenche o id autoincrementado gerado pelo SQLite.
     *
     * @param peca Objeto a ser salvo.
     * @return O mesmo objeto, agora com o ID preenchido.
     */
    public Peca salvar(Peca peca) {
        String sql = "INSERT INTO pecas (codigo, nome, preco, estoque) VALUES (?, ?, ?, ?);";

        try (Connection conn = ConexaoFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Parâmetros começam no índice 1!
            stmt.setString(1, peca.getCodigo());
            stmt.setString(2, peca.getNome());
            stmt.setDouble(3, peca.getPreco());
            stmt.setInt(4, peca.getEstoque());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                // Resgata a chave primária gerada e injeta de volta no objeto da memória.
                try (ResultSet chaves = stmt.getGeneratedKeys()) {
                    if (chaves.next()) {
                        peca.setId(chaves.getLong(1));
                    }
                }
                System.out.println("✅ [AutoTech] Peça salva com ID gerado: " + peca.getId());
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro na Missão 2 (salvar): " + e.getMessage());
        }

        return peca;
    }

    /**
     * MISSÃO 3: CONSULTA GERAL DE PEÇAS (SELECT)
     * Consulta todas as peças ordenadas por nome e devolve uma List<Peca>.
     *
     * @return Lista de peças encontradas no banco (vazia se não houver nenhuma).
     */
    public List<Peca> listarTodas() {
        List<Peca> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, nome, preco, estoque FROM pecas ORDER BY nome;";

        try (Connection conn = ConexaoFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Navega por todas as linhas devolvidas pelo banco.
            while (rs.next()) {
                Peca p = new Peca(
                        rs.getLong("id"),
                        rs.getString("codigo"),
                        rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("estoque")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro na Missão 3 (listarTodas): " + e.getMessage());
        }

        return lista;
    }

    /**
     * MISSÃO 4: CONSULTA POR CÓDIGO ESPECÍFICO (FILTRAGEM)
     * Busca uma peça pelo código único (ex: "PAS-101").
     *
     * @param codigo Código alfanumérico da peça.
     * @return Objeto Peca se existir, ou null se não encontrada.
     */
    public Peca buscarPorCodigo(String codigo) {
        String sql = "SELECT id, codigo, nome, preco, estoque FROM pecas WHERE codigo = ?;";

        try (Connection conn = ConexaoFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {
                // Como "codigo" é UNIQUE, no máximo uma linha retorna -> if, não while.
                if (rs.next()) {
                    return new Peca(
                            rs.getLong("id"),
                            rs.getString("codigo"),
                            rs.getString("nome"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro na Missão 4 (buscarPorCodigo): " + e.getMessage());
        }

        // Não encontrou nada.
        return null;
    }

    /**
     * MISSÃO 5: BAIXA DE ESTOQUE NO BALCÃO (UPDATE)
     * Subtrai a quantidade retirada do estoque, sem permitir estoque negativo.
     *
     * @param id Identificador da peça.
     * @param quantidadeRetirada Quantidade a subtrair.
     * @return true se atualizou (sucesso), false se estoque insuficiente ou ID inexistente.
     */
    public boolean darBaixaEstoque(Long id, int quantidadeRetirada) {
        String sql = "UPDATE pecas SET estoque = estoque - ? WHERE id = ? AND estoque >= ?;";

        try (Connection conn = ConexaoFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, quantidadeRetirada);  // quanto subtrair
            stmt.setLong(2, id);                  // qual peça
            stmt.setInt(3, quantidadeRetirada);   // trava: só atualiza se houver estoque suficiente

            int linhas = stmt.executeUpdate();
            // Se nenhuma linha foi afetada, o ID não existe OU o estoque era insuficiente.
            return linhas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erro na Missão 5 (darBaixaEstoque): " + e.getMessage());
            return false;
        }
    }
}

package br.com.bookstore.main;

import br.com.bookstore.dao.LivroDAO;
import br.com.bookstore.dao.LivroDAOSqlite;
import br.com.bookstore.model.Livro;

import java.util.List;

/**
 * Roteiro canônico de testes do catálogo BookStore Enterprise.
 */
public class Main {

    public static void main(String[] args) {

        // 1. Aplica DIP: a variável é do tipo da INTERFACE, não da implementação.
        LivroDAO dao = new LivroDAOSqlite();

        System.out.println("=== 1) PERSISTINDO 3 OBRAS (Create) ===");
        Livro l1 = new Livro("Clean Code", "Robert C. Martin", 189.90);
        Livro l2 = new Livro("Design Patterns", "Erich Gamma et al.", 215.00);
        Livro l3 = new Livro("Refactoring", "Martin Fowler", 199.50);
        dao.salvar(l1);
        dao.salvar(l2);
        dao.salvar(l3);
        System.out.println("IDs gerados -> " + l1.getId() + ", " + l2.getId() + ", " + l3.getId());

        System.out.println("\n=== 2) CONSULTA DO LIVRO ID 2 (Read via Optional) ===");
        dao.buscarPorId(2L).ifPresentOrElse(
                livro -> System.out.println("✅ Encontrado: " + livro),
                () -> System.out.println("⚠️ Nenhum livro com ID 2.")
        );

        System.out.println("\n=== 3) CONSULTA DE ID INEXISTENTE 999 (sem NullPointerException) ===");
        dao.buscarPorId(999L).ifPresentOrElse(
                livro -> System.out.println("✅ Encontrado: " + livro),
                () -> System.out.println("⚠️ Nenhum livro com ID 999 (tratado com segurança).")
        );

        System.out.println("\n=== 4) LISTAGEM COMPLETA (Read em lote) ===");
        List<Livro> catalogo = dao.listarTodos();
        System.out.println("------------------------------------------------------------------------");
        System.out.printf("%-4s | %-30s | %-22s | %s%n", "ID", "TÍTULO", "AUTOR", "PREÇO");
        System.out.println("------------------------------------------------------------------------");
        for (Livro livro : catalogo) {
            System.out.println(livro);
        }
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Total de obras no catálogo: " + catalogo.size());
    }
}

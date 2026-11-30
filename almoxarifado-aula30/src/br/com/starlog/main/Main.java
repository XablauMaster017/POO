package br.com.starlog.main;

import br.com.starlog.dao.ProdutoDAO;
import br.com.starlog.dao.ProdutoDAOSqlite;
import br.com.starlog.model.Produto;

import java.util.List;

/**
 * Simulação de negócio do Almoxarifado StarLog - ciclo CRUD completo.
 */
public class Main {

    public static void main(String[] args) {

        ProdutoDAO dao = new ProdutoDAOSqlite();

        System.out.println("=== 1) CREATE: cadastrando 2 itens ===");
        Produto teclado = new Produto("Teclado Mecânico RGB", 259.90, 10);
        Produto mousepad = new Produto("Mousepad Speed XL", 79.90, 25);
        dao.salvar(teclado);
        dao.salvar(mousepad);
        System.out.println("IDs gerados -> Teclado: " + teclado.getId()
                + " | Mousepad: " + mousepad.getId());

        System.out.println("\n=== 2) READ: listando todos ===");
        imprimirCatalogo(dao.listarTodos());

        System.out.println("\n=== 3) UPDATE: Teclado -> estoque 15, preço 289.90 ===");
        teclado.setEstoque(15);
        teclado.setPreco(289.90);
        boolean atualizado = dao.atualizar(teclado);
        System.out.println("Retorno do atualizar(): " + atualizado);
        dao.buscarPorId(teclado.getId())
                .ifPresent(p -> System.out.println("Registro atualizado -> " + p));

        System.out.println("\n=== 4) DELETE ===");
        boolean removido = dao.excluir(mousepad.getId());
        System.out.println("Removendo Mousepad (ID " + mousepad.getId() + ") -> " + removido);
        boolean removidoInexistente = dao.excluir(888L);
        System.out.println("Removendo ID inexistente (888) -> " + removidoInexistente
                + " (tratado sem travar)");

        System.out.println("\n=== 5) FINAL STATE: deve restar 1 produto ===");
        List<Produto> finais = dao.listarTodos();
        imprimirCatalogo(finais);
        System.out.println("Produtos restantes no banco: " + finais.size());
    }

    private static void imprimirCatalogo(List<Produto> produtos) {
        System.out.println("----------------------------------------------------------------");
        if (produtos.isEmpty()) {
            System.out.println("(nenhum produto cadastrado)");
        } else {
            for (Produto p : produtos) {
                System.out.println(p);
            }
        }
        System.out.println("----------------------------------------------------------------");
    }
}

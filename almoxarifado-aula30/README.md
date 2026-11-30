# Almoxarifado StarLog — Lista Oficial Aula 30 (CRUD Completo)

Projeto Java com pacotes `br.com.starlog.*`, persistência em SQLite (`almoxarifado.db`).

## Dependências (já na pasta `lib/`)
- `sqlite-jdbc-3.45.1.0.jar`
- `slf4j-api-1.7.36.jar`
- `slf4j-simple-1.7.36.jar`

## Como rodar
```bash
# Linux/Mac
javac -cp "lib/*" -d bin $(find src -name "*.java")
java -cp "bin:lib/*" br.com.starlog.main.Main

# Windows (PowerShell) — note o ';' no classpath
javac -cp "lib/*" -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp "bin;lib/*" br.com.starlog.main.Main
```

## Arquitetura
- `model/Produto` — validações (nome ≥ 3, preço > 0, estoque ≥ 0); setPreco/setEstoque revalidam
- `dao/ProdutoDAO` — interface com as 5 operações: salvar, buscarPorId, listarTodos, atualizar, excluir
- `dao/ProdutoDAOSqlite` — CRUD; `atualizar`/`excluir` retornam `linhasAfetadas > 0`; `listarTodos` ORDER BY nome
- `factory/ConexaoFactory` — conexão JDBC
- `main/Main` — ciclo completo: Create 2, Read, Update (teclado), Delete (mousepad + ID inexistente), estado final = 1

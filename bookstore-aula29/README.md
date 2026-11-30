# BookStore — Lista Oficial Aula 29 (Padrão DAO + Optional)

Projeto Java com pacotes `br.com.bookstore.*`, persistência em SQLite (`bookstore.db`).

## Dependências (já na pasta `lib/`)
- `sqlite-jdbc-3.45.1.0.jar`
- `slf4j-api-1.7.36.jar`
- `slf4j-simple-1.7.36.jar`

No VS Code, com a extensão de Java, adicione os 3 JARs ao *Referenced Libraries*
(ou mantenha-os em `lib/` — o VS Code costuma reconhecer automaticamente).

## Como rodar
```bash
# Linux/Mac
javac -cp "lib/*" -d bin $(find src -name "*.java")
java -cp "bin:lib/*" br.com.bookstore.main.Main

# Windows (PowerShell) — note o ';' no classpath
javac -cp "lib/*" -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp "bin;lib/*" br.com.bookstore.main.Main
```

## Arquitetura
- `model/Livro` — dois construtores (com/sem id) + validações (título ≥ 2, autor não vazio, preço > 0)
- `dao/LivroDAO` — interface (contrato): `salvar`, `buscarPorId` → `Optional<Livro>`, `listarTodos`
- `dao/LivroDAOSqlite` — DDL no construtor, `mapearLinha`, INSERT com `RETURN_GENERATED_KEYS`
- `factory/ConexaoFactory` — conexão JDBC
- `main/Main` — roteiro: cria 3 livros, busca ID 2, busca ID 999 (sem NPE via Optional), lista todos

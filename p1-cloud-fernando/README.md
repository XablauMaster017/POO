# p1-cloud-fernando — NexusCloud Manager (Avaliação P1)

Projeto Java **sem build tools** (VS Code → F1 → *Create Java Project* → *No build tools*).
Todas as classes ficam em `src/` (pacote default), como o setup da prova pede.

## Como rodar
No VS Code: abra a pasta, abra `src/MainCloud.java` e clique em **Run**.

Pela linha de comando:
```bash
javac -d bin src/*.java
java -cp bin MainCloud
```

## Saída esperada (passo 6 comentado)
```
✅ Container 1 alocado com sucesso: API Gateway
🛡️ Exceção capturada com elegância -> Falha Crítica: Memória RAM insuficiente no servidor 192.168.0.1.
💰 Fatura ativa do cliente Wayne Enterprises: R$ 5.5
```

## Sobre o PASSO 6 (crash proposital)
A prova pede testar a `ServidorOfflineException` (unchecked) **sem try-catch**, deixando
o erro vermelho aparecer. Essa linha está **comentada** em `MainCloud.java` para o programa
rodar até o fim. Para ver o crash: descomente a linha indicada e rode de novo — como `main`
já declara `throws Exception`, o projeto continua compilando e a exceção estoura no console.

## Classes
- `Cliente`, `Servidor`, `Container` — POJOs com `equals`/`hashCode` por CPF / IP / ID (RN01)
- `CloudManager` — `Map<Cliente, Set<Servidor>>` = `HashMap` + `HashSet` (RN02)
- `ServidorOfflineException` (unchecked) e `CapacidadeExcedidaException` (checked) (RN03)
- `calcularRamEmUso` / `calcularFaturaAtiva` — Streams, sem `for`/`while`/`if` (RN04)
- `MainCloud` — roteiro de 10 passos

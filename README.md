# Design Patterns em Java

Projeto exemplo implementando 3 padrões de projeto:

- **Factory Method** → criação de notificações (Email, SMS).
- **Observer** → sistema de alertas para usuários.
- **Singleton** → gerenciador de configurações globais.

## Estrutura do projeto
- `factory/` → classes relacionadas ao Factory Method.
- `observer/` → classes relacionadas ao Observer.
- `singleton/` → classe Singleton de configuração.
- `App.java` → classe principal de execução.

## Como rodar
```bash
cd src
javac App.java factory/*.java observer/*.java singleton/*.java
java App
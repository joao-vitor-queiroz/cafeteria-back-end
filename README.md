# cafeteria-back-end

Projeto final da cadeira de Programação Orientada a Objetos.

API da cafeteria feita com **Spring Boot**, organizada em camadas (Controller → Service → Repository → Model).

---

# Integrantes da equipe

Fernando Erivan <br>
João Vitor <br>
Kaio Gabriel <br>
Suedson Fernando

---

## 🧩 Diagrama de Classes

![Diagrama de classes da Cafeteria Back-End](docs/diagrama-cafeteria.png)

> ℹ️ **Legenda:** classes com borda **contínua** já estão implementadas no código (`Cliente` e `Ingredientes`). Classes com borda **tracejada** são uma proposta, pois ainda estão vazias, e devem ser validadas pelo grupo. O código-fonte do diagrama está em [`docs/diagrama-cafeteria.dot`](docs/diagrama-cafeteria.dot).

| Classe | Papel no sistema |
| --- | --- |
| `Cliente` | Pessoa que faz pedidos |
| `Pedido` | Compra feita por um cliente, com um ou mais produtos |
| `Produto` | Item do cardápio |
| `Ingredientes` | Insumos usados no preparo dos produtos |
| `CartaoFidelidade` | Pontos acumulados pelo cliente |

---

## 📁 Estrutura do projeto

```text
src/main/java/com/example/demo/
├── controller/   # Endpoints da API
├── service/      # Regras de negócio
├── repository/   # Acesso ao banco de dados
└── model/        # Entidades (Cliente, Pedido, Produto, Ingredientes, CartaoFidelidade)
```

---

## 🗄️ Banco de dados

PostgreSQL na **Neon**, com o schema controlado por migrations **Flyway** (`src/main/resources/db/migration`). O Hibernate só valida (`ddl-auto=validate`).

Antes de rodar, defina as variáveis de ambiente (por exemplo em um arquivo `.env` na raiz, que já está no `.gitignore`):

```text
NEON_DB_URL=jdbc:postgresql://<host>/<database>?sslmode=require
NEON_DB_USER=<usuario>
NEON_DB_PASSWORD=<senha>
```

Depois é só iniciar a aplicação (`./mvnw spring-boot:run` ou pelo VS Code com `envFile` apontando para o `.env`). Na primeira execução o Flyway cria as tabelas.
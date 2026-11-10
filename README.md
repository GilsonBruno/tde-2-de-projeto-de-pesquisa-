# Gerenciador de Estoque — Padrão DAO

Atividade da 2ª avaliação da disciplina **Padrões de Projeto** — Profa. Aline Lopes.

## Informações do projeto
- **Projeto:** Gerenciador de Estoque (StockFlow Manager)
- **Disciplina:** Padrões de Projeto — 2ª avaliação
- **Professora:** Aline Lopes
- **Linguagem:** Java 11+
- **Padrão de projeto:** DAO (Data Access Object)
- **Funcionalidades:** CRUD de produtos (criar, listar, buscar, atualizar e deletar)
- **Fontes de dados:** memória e arquivo CSV, trocáveis sem alterar a regra de negócio

## Equipe
- Gilson Bruno Pereira Furtado
- Matheus Gabriel Santos Silva
- Josemias Cardoso Vale

## Descrição
Aplicação Java que gerencia produtos de um estoque com operações CRUD
(Criar, Ler, Atualizar, Deletar). Usa o padrão **DAO (Data Access Object)**
para separar o acesso aos dados da lógica de negócio.

## Estrutura
```
estoque-dao-java/src/br/com/estoque/
├── Principal.java              # Demonstração (main)
├── model/Produto.java          # Entidade
├── dao/ProdutoDAO.java         # Interface DAO (contrato)
├── dao/ProdutoDAOMemoria.java  # Fonte de dados em memória (simula banco)
├── dao/ProdutoDAOArquivo.java  # Fonte de dados em arquivo CSV
└── service/ProdutoService.java # Regras de negócio
```

## Como o padrão resolve o problema
- `ProdutoService` depende só da interface `ProdutoDAO`, recebida no construtor.
- Cada fonte de dados é uma classe que implementa `ProdutoDAO`.
- Para trocar a fonte (ex.: banco relacional → arquivo), basta passar outra
  implementação ao serviço. **Nenhuma linha da camada de negócio muda.**
- Uma nova fonte (ex.: `ProdutoDAOJdbc` com MySQL) só precisa implementar a interface.

## Como executar (Java 11+)
```bash
cd estoque-dao-java
javac -d out $(find src -name "*.java")
java -cp out br.com.estoque.Principal
```
A classe `Principal` executa o mesmo CRUD primeiro em memória e depois em
arquivo (`produtos.csv`), mostrando a troca da fonte sem alterar o serviço.

# StockFlow Manager

Atividade
que corresponderá a nota 100% da 2avaliação da disciplina Padrões de Projeto



Em equipe de 3 componentes realizar a atividade
abaixo:


 


Desenvolva uma aplicação que gerencie uma lista
de produtos em um estoque. A aplicação deve permitir a realização de operações
CRUD (Criar, Ler, Atualizar e Deletar) sobre os dados dos produtos.


Para facilitar a manutenção e evolução da
aplicação, é necessário separar as operações de acesso aos dados da lógica de
negócios. Além disso, se for necessário mudar a fonte de dados no futuro (por
exemplo, de um banco de dados relacional para um sistema de arquivos), essa
mudança deve ser feita sem impacto na camada de negócios. Para resolver esse
problema, utilize o padrão DAO (Data Access Object) ou Hexagonal, que permitirá
desacoplar a lógica de negócios do acesso aos dados, proporcionando
flexibilidade na troca de fontes de dados.


Demonstre a solução em uma classe Principal,
onde as operações CRUD funcionem normalmente e a troca da fonte de dados possa
ser realizada sem modificar a lógica de negócios.


 


Nota: O Projeto deverá ser realizado na linguagem
Java, criar um arquivo README.MD (com as informações do projeto e os nomes
completos dos componentes da equipe), ao final encaminhar o link no github para
acesso ao projeto no classroom.

Qualquer dúvida quanto a correção da nota falar com a Profa. Aline Lopes.

This project was built with [Lovable](https://lovable.dev).

## Build with Lovable

Continue developing this project in the [Lovable editor](https://lovable.dev/projects/6830e2c9-5aa6-44da-8ac2-7dc344f9c870).

- **Ship faster**: describe what you want to build and Lovable handles the code.
- **Stay in sync**: every change made in Lovable is committed straight to this repository.
- **Full ownership**: this code is yours. Push to `main` on GitHub and your changes sync back into Lovable, ready for your next prompt.

## Development

Prefer working locally? You need Node.js and npm — [install with nvm](https://github.com/nvm-sh/nvm#installing-and-updating).

```sh
git clone <this-repository-url>
cd <repository-name>
npm i
npm run dev
```

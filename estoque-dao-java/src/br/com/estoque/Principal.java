package br.com.estoque;

import br.com.estoque.dao.ProdutoDAO;
import br.com.estoque.dao.ProdutoDAOArquivo;
import br.com.estoque.dao.ProdutoDAOMemoria;
import br.com.estoque.model.Produto;
import br.com.estoque.service.ProdutoService;
import java.io.File;

/** Demonstra o CRUD com duas fontes de dados diferentes, sem mudar a lógica de negócio. */
public class Principal {

    public static void main(String[] args) {
        System.out.println("===== FONTE DE DADOS: MEMÓRIA =====");
        executarCrud(new ProdutoDAOMemoria());

        System.out.println("\n===== FONTE DE DADOS: ARQUIVO (produtos.csv) =====");
        new File("produtos.csv").delete(); // começa com arquivo limpo
        executarCrud(new ProdutoDAOArquivo("produtos.csv"));
    }

    /** A mesma lógica roda para qualquer implementação de ProdutoDAO. */
    private static void executarCrud(ProdutoDAO fonte) {
        ProdutoService service = new ProdutoService(fonte);

        // CREATE
        service.cadastrar(new Produto(1, "Teclado", 10, 120.00));
        service.cadastrar(new Produto(2, "Mouse", 25, 59.90));
        service.cadastrar(new Produto(3, "Monitor", 5, 899.00));
        System.out.println("Após cadastrar:");
        service.listar().forEach(p -> System.out.println("  " + p));

        // READ
        System.out.println("Buscar id 2: " + service.buscar(2));

        // UPDATE
        service.atualizar(new Produto(2, "Mouse Gamer", 30, 149.90));
        System.out.println("Após atualizar id 2: " + service.buscar(2));

        // DELETE
        service.remover(1);
        System.out.println("Após remover id 1:");
        service.listar().forEach(p -> System.out.println("  " + p));

        // Regra de negócio
        try {
            service.cadastrar(new Produto(4, "Cabo", -1, 10));
        } catch (IllegalArgumentException e) {
            System.out.println("Validação: " + e.getMessage());
        }
    }
}

package br.com.estoque.dao;

import br.com.estoque.model.Produto;
import java.util.List;
import java.util.Optional;

/** Contrato DAO: a camada de negócio depende apenas desta interface. */
public interface ProdutoDAO {
    void inserir(Produto produto);
    Optional<Produto> buscarPorId(int id);
    List<Produto> listarTodos();
    void atualizar(Produto produto);
    void deletar(int id);
}

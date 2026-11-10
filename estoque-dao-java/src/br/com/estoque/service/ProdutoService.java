package br.com.estoque.service;

import br.com.estoque.dao.ProdutoDAO;
import br.com.estoque.model.Produto;
import java.util.List;

/**
 * Camada de negócio. Conhece apenas a interface ProdutoDAO,
 * por isso a fonte de dados pode ser trocada sem alterar esta classe.
 */
public class ProdutoService {
    private final ProdutoDAO dao;

    public ProdutoService(ProdutoDAO dao) { this.dao = dao; }

    public void cadastrar(Produto p) {
        validar(p);
        if (dao.buscarPorId(p.getId()).isPresent())
            throw new IllegalArgumentException("Já existe produto com id " + p.getId());
        dao.inserir(p);
    }

    public Produto buscar(int id) {
        return dao.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + id));
    }

    public List<Produto> listar() { return dao.listarTodos(); }

    public void atualizar(Produto p) {
        validar(p);
        buscar(p.getId());
        dao.atualizar(p);
    }

    public void remover(int id) {
        buscar(id);
        dao.deletar(id);
    }

    private void validar(Produto p) {
        if (p.getNome() == null || p.getNome().isBlank())
            throw new IllegalArgumentException("Nome é obrigatório");
        if (p.getQuantidade() < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa");
        if (p.getPreco() < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
    }
}

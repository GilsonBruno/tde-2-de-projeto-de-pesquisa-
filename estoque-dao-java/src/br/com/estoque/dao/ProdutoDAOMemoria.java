package br.com.estoque.dao;

import br.com.estoque.model.Produto;
import java.util.*;

/** Implementação DAO que guarda os produtos em memória (simula um banco de dados). */
public class ProdutoDAOMemoria implements ProdutoDAO {
    private final Map<Integer, Produto> tabela = new LinkedHashMap<>();

    @Override public void inserir(Produto p) { tabela.put(p.getId(), p); }
    @Override public Optional<Produto> buscarPorId(int id) { return Optional.ofNullable(tabela.get(id)); }
    @Override public List<Produto> listarTodos() { return new ArrayList<>(tabela.values()); }
    @Override public void atualizar(Produto p) { tabela.put(p.getId(), p); }
    @Override public void deletar(int id) { tabela.remove(id); }
}

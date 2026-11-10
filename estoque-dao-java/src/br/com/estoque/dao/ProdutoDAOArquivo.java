package br.com.estoque.dao;

import br.com.estoque.model.Produto;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Implementação DAO que persiste os produtos em um arquivo texto (CSV). */
public class ProdutoDAOArquivo implements ProdutoDAO {
    private final Path arquivo;

    public ProdutoDAOArquivo(String caminho) {
        this.arquivo = Paths.get(caminho);
        try {
            if (!Files.exists(arquivo)) Files.createFile(arquivo);
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    private List<Produto> ler() {
        try {
            List<Produto> lista = new ArrayList<>();
            for (String linha : Files.readAllLines(arquivo, StandardCharsets.UTF_8)) {
                if (linha.isBlank()) continue;
                String[] c = linha.split(";");
                lista.add(new Produto(Integer.parseInt(c[0]), c[1], Integer.parseInt(c[2]), Double.parseDouble(c[3])));
            }
            return lista;
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    private void gravar(List<Produto> lista) {
        List<String> linhas = new ArrayList<>();
        for (Produto p : lista)
            linhas.add(p.getId() + ";" + p.getNome() + ";" + p.getQuantidade() + ";" + p.getPreco());
        try { Files.write(arquivo, linhas, StandardCharsets.UTF_8); }
        catch (IOException e) { throw new UncheckedIOException(e); }
    }

    @Override public void inserir(Produto p) { List<Produto> l = ler(); l.add(p); gravar(l); }
    @Override public Optional<Produto> buscarPorId(int id) {
        return ler().stream().filter(p -> p.getId() == id).findFirst();
    }
    @Override public List<Produto> listarTodos() { return ler(); }
    @Override public void atualizar(Produto p) {
        List<Produto> l = ler();
        l.replaceAll(x -> x.getId() == p.getId() ? p : x);
        gravar(l);
    }
    @Override public void deletar(int id) { List<Produto> l = ler(); l.removeIf(p -> p.getId() == id); gravar(l); }
}

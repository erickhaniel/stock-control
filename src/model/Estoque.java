package model;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<Produto> produtos = new ArrayList<>();

    // CREATE
    public boolean adicionarProduto(Produto produto) {
        if (buscarPorNome(produto.getNome()) != null) {
            return false; // produto duplicado
        }
        produtos.add(produto);
        return true;
    }

    // READ
    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }

        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    public Produto buscarPorNome(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    // UPDATE
    public boolean atualizarQuantidade(String nome, int novaQuantidade) {
        Produto p = buscarPorNome(nome);
        if (p == null) return false;

        p.setQuantidade(novaQuantidade);
        return true;
    }

    // DELETE
    public boolean removerProduto(String nome) {
        Produto p = buscarPorNome(nome);
        if (p == null) return false;

        produtos.remove(p);
        return true;
    }
}
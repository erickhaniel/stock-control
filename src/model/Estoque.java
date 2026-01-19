package model;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<Produto> produtos = new ArrayList<>();

   
    public boolean adicionarProduto(Produto produto) {
        if (buscarPorNome(produto.getNome()) != null) {
            return false; 
        }
        produtos.add(produto);
        return true;
    }

  
    public List<Produto> listarProdutos() {
       return produtos ;
    }

    public Produto buscarPorNome(String nome) {
        for (Produto p : produtos) {
        	if (p.getNome().trim().equalsIgnoreCase(nome.trim())) {
                return p;
            }
        }
        return null;
    }

    public List<Produto> buscarPorTrecho(String trecho) {
        List<Produto> encontrados = new ArrayList<>();

        for (Produto p : produtos) {
            if (p.getNome().toLowerCase()
                  .contains(trecho.toLowerCase().trim())) {
                encontrados.add(p);
            }
        }

        return encontrados;
    }

    
    
    
  
    public boolean atualizarQuantidade(String nome, int novaQuantidade) {
        Produto p = buscarPorNome(nome);
        if (p == null) return false;

        p.setQuantidade(novaQuantidade);
        return true;
    }

   
    public boolean removerProduto(String nome) {
        Produto p = buscarPorNome(nome);
        if (p == null) return false;

        produtos.remove(p);
        return true;
    }
}
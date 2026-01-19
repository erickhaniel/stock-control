package app;

import java.util.List;
import java.util.Scanner;
import model.Estoque;
import model.Produto;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estoque estoque = new Estoque();

        int opcao;

        do {
            System.out.println("\n=== MENU ESTOQUE ===");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Atualizar quantidade");
            System.out.println("5 - Remover produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = sc.nextLine();

                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();

                    boolean adicionado = estoque.adicionarProduto(
                            new Produto(nome, qtd)
                    );

                    if (adicionado) {
                        System.out.println("Produto adicionado.");
                    } else {
                        System.out.println("Produto já existe.");
                    }
                    break;

                case 2:
                    if (estoque.listarProdutos().isEmpty()) {
                        System.out.println("Estoque vazio.");
                    } else {
                        for (Produto prod : estoque.listarProdutos()) {
                            System.out.println(prod);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite parte do nome: ");
                    String termo = sc.nextLine();

                    List<Produto> sugestoes = estoque.buscarPorTrecho(termo);

                    if (sugestoes.isEmpty()) {
                        System.out.println("Nenhum produto encontrado.");
                        break;
                    }

                    System.out.println("Selecione o produto:");
                    for (int i = 0; i < sugestoes.size(); i++) {
                        System.out.println((i + 1) + " - " + sugestoes.get(i));
                    }

                    System.out.print("Escolha pelo número: ");
                    int escolha = sc.nextInt();
                    sc.nextLine();

                    if (escolha < 1 || escolha > sugestoes.size()) {
                        System.out.println("Opção inválida.");
                        break;
                    }

                    Produto selecionado = sugestoes.get(escolha - 1);
                    System.out.println("Produto escolhido:");
                    System.out.println(selecionado);
                    break;

                case 4:
                    System.out.print("Nome do produto: ");
                    nome = sc.nextLine();

                    System.out.print("Nova quantidade: ");
                    qtd = sc.nextInt();

                    if (estoque.atualizarQuantidade(nome, qtd)) {
                        System.out.println("Quantidade atualizada.");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Nome do produto: ");
                    nome = sc.nextLine();

                    if (estoque.removerProduto(nome)) {
                        System.out.println("Produto removido.");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
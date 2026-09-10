package supermercado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Produto> estoque = inicializarEstoque();
        Pedido pedidoAtual = null;

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Novo pedido");
            System.out.println("2. Realizar pagamento");
            System.out.println("0. Sair");
            System.out.print("Informe uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    Cliente cliente = new Cliente(nome, cpf);
                    pedidoAtual = new Pedido(cliente);

                    boolean adicionarMais = true;
                    while (adicionarMais) {
                        System.out.println("\nProdutos disponíveis:");
                        for (int i = 0; i < estoque.size(); i++) {
                            Produto p = estoque.get(i);
                            System.out.printf("%d) %s - R$ %.2f (Estoque: %d)\n", 
                                (i + 1), p.getDescricao(), p.getPreco(), p.getQuantidadeEstoque());
                        }

                        System.out.print("Selecione o número do produto -- ou 0 para finalizar itens: ");
                        int prodOpcao = scanner.nextInt();
                        
                        if (prodOpcao == 0) {
                            adicionarMais = false;
                        } else if (prodOpcao > 0 && prodOpcao <= estoque.size()) {
                            Produto pSelecionado = estoque.get(prodOpcao - 1);
                            System.out.print("Quantidade desejada: ");
                            int qtd = scanner.nextInt();

                            if (pSelecionado.baixarEstoque(qtd)) {
                                Item item = new Item(pSelecionado, qtd);
                                pedidoAtual.adicionarItem(item);
                                System.out.println("Item adicionado com sucesso!");
                            } else {
                                System.out.println("Quantidade indisponível em estoque.");
                            }
                        } else {
                            System.out.println("Opção de produto inválida.");
                        }
                    }
                    break;

                case 2:
                    if (pedidoAtual == null || pedidoAtual.getItens().isEmpty()) {
                        System.out.println("Nenhum pedido ativo ou sem itens cadastrados.");
                        break;
                    }

                    double total = pedidoAtual.calcularTotal();
                    System.out.printf("Total do pedido para %s: R$ %.2f\n", 
                        pedidoAtual.getCliente().getName(), total);

                    System.out.println("Formas de pagamento:");
                    TipoPagamento[] pagamentos = TipoPagamento.values();
                    for (int i = 0; i < pagamentos.length; i++) {
                        System.out.printf("%d) %s\n", (i + 1), pagamentos[i]);
                    }
                    System.out.print("Opção de pagamento: ");
                    int pagOpcao = scanner.nextInt();

                    if (pagOpcao > 0 && pagOpcao <= pagamentos.length) {
                        pedidoAtual.setPagamento(pagamentos[pagOpcao - 1]);
                        System.out.printf("Pagamento efetuado via %s! Pedido finalizado.\n", 
                            pedidoAtual.getPagamento());
                        pedidoAtual = null;
                    } else {
                        System.out.println("Opção de pagamento inválida.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    private static List<Produto> inicializarEstoque() {
        List<Produto> estoque = new ArrayList<>();
        estoque.add(new Produto(Descricao.Arroz, 25.50, 10));
        estoque.add(new Produto(Descricao.Feijão, 8.90, 15));
        estoque.add(new Produto(Descricao.Farinha, 5.00, 20));
        estoque.add(new Produto(Descricao.Leite, 4.50, 30));
        return estoque;
    }
}
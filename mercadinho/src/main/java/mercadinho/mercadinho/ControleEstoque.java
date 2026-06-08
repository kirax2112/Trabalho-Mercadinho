package mercadinho.mercadinho;

import java.util.Scanner;

public class ControleEstoque {

    public ListaProdutos listaProdutos;
    public Produtos carrinho[];

 
    public ControleEstoque() {
        listaProdutos = new ListaProdutos();
        carrinho = new Produtos[0];
    }

    public void mostraMenu() {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n===== PRODUTOS DISPONiVEIS NO MERCADO =====");
            listaProdutos.listar();
            
            System.out.println("\n================ OPCOES DE GESTAO =================");
            System.out.println("[1] Comprar um produto (Adicionar ao seu Carrinho)");
            System.out.println("[2] Ver seus PRODUTOS COMPRADOS (Alterar/Excluir)");
            System.out.println("[3] Criar/Cadastrar novo produto no catalogo");
            System.out.println("[4] Buscar produto no estoque");
            System.out.println("[0] Sair para o menu principal");
            System.out.print("Digite a opcao: ");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    realizarCompra();
                    break;

                case 2:
                    listarProdutosComprados();
                    if (carrinho.length > 0) {
                        System.out.println("\n[1] Alterar quantidade comprada");
                        System.out.println("[2] Deletar/Remover produto da lista");
                        System.out.println("[0] Voltar");
                        System.out.print("Escolha uma acao: ");
                        int subOp = sc.nextInt();
                        
                        if (subOp == 1) {
                            System.out.print("Digite o codigo del producto para alterar: ");
                            int codAlt = sc.nextInt();
                            alterarQuantidadeCompra(codAlt);
                        } else if (subOp == 2) {
                            System.out.print("Digite o codigo del producto para remover: ");
                            int codDel = sc.nextInt();
                            excluirProdutoCompra(codDel);
                        }
                    }
                    break;

                case 3:
                    Produtos novo = new Produtos();
                    novo.lerCodigo();
                    if (listaProdutos.buscar(novo.codigo) == -1) {
                        novo.lerDados();
                        listaProdutos.adicionar(novo);
                        System.out.println("\nProduto criado e adicionado ao catalogo geral!");
                    } else {
                        System.out.println("Erro: Já existe um produto com esse codigo.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o codigo para buscar: ");
                    int b = sc.nextInt();
                    int achado = listaProdutos.buscar(b);
                    if (achado >= 0) {
                        listaProdutos.getLista()[achado].imprime();
                    } else {
                        System.out.println("Produto nao existe no estoque.");
                    }
                    break;
            }
        } while (op != 0);
    }

    public void realizarCompra() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nDigite o codigo do produto que deseja comprar: ");
        int codigo = sc.nextInt();

        int posicao = listaProdutos.buscar(codigo);
        if (posicao == -1) {
            System.out.println("Produto nao encontrado no catalogo.");
            return;
        }

        Produtos produto = listaProdutos.getLista()[posicao];
        System.out.println("\nProduto selecionado: " + produto.nome);
        System.out.println("Estoque disponivel: " + produto.estoque);
        System.out.print("Quantidade desejada: ");
        int quantidade = sc.nextInt();

        if (quantidade > produto.estoque) {
            System.out.println("\nEstoque insuficiente!");
            return;
        }

        double total = cantidadADouble(quantidade) * produto.preco;

      
        produto.estoque = produto.estoque - quantidade;
        listaProdutos.salvarAlteraciones();

      
        Produtos itemComprado = new Produtos();
        itemComprado.codigo = produto.codigo;
        itemComprado.nome = produto.nome;
        itemComprado.preco = produto.preco;
        itemComprado.estoque = quantidade; 

        adicionarAoCarrinho(itemComprado);
        System.out.printf("\n===== COMPRA REALIZADA! TOTAL: R$ %.2f =====\n", total);
    }

    public void listarProdutosComprados() {
        if (carrinho.length == 0) {
            System.out.println("\nSeu carrinho esta vazio! Você nao comprou nada ainda.");
            return;
        }
        System.out.println("\n===== SEUS PRODUTOS COMPRADOS (CARRINHO) =====");
        System.out.println("=================================================");
        System.out.println(" COD | PRODUTO        | QTD COMPRADA | TOTAL ITEM");
        System.out.println("=================================================");
        double totalGeral = 0;
        for (Produtos p : carrinho) {
            double totalItem = cantidadADouble(p.estoque) * p.preco;
            totalGeral += totalItem;
            System.out.printf(" %-3d | %-14s | %-12d | R$ %.2f\n", p.codigo, p.nome, p.estoque, totalItem);
        }
        System.out.println("====================================================");
        System.out.printf(" TOTAL ACUMULADO DO CARRINHO: R$ %.2f\n", totalGeral);
        System.out.println("====================================================");
    }

    public void alterarQuantidadeCompra(int codigo) {
        int posCarrinho = buscarNoCarrinho(codigo);
        if (posCarrinho == -1) {
            System.out.println("Produto nao esta no carrinho.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        int posEstoque = listaProdutos.buscar(codigo);

        System.out.print("Digite a nova quantidade total que deseja levar: ");
        int nuevaQtd = sc.nextInt();

  
        int stockMaximoMercado = listaProdutos.getLista()[posEstoque].estoque + carrinho[posCarrinho].estoque;

        if (nuevaQtd > stockMaximoMercado) {
            System.out.println("Erro: Não há estoque suficiente no mercado para essa quantidade!");
            return;
        }

        listaProdutos.getLista()[posEstoque].estoque = stockMaximoMercado - nuevaQtd;
        listaProdutos.salvarAlteraciones();

        carrinho[posCarrinho].estoque = nuevaQtd;
        System.out.println("Quantidade atualizada no seu carrinho com sucesso!");
    }

    public void excluirProdutoCompra(int codigo) {
        int posCarrinho = buscarNoCarrinho(codigo);
        if (posCarrinho == -1) {
            System.out.println("Produto nao encontrado no carrinho.");
            return;
        }

       
        int posEstoque = listaProdutos.buscar(codigo);
        listaProdutos.getLista()[posEstoque].estoque += carrinho[posCarrinho].estoque;
        listaProdutos.salvarAlteraciones();

        Produtos listaNova[] = new Produtos[carrinho.length - 1];
        int j = 0;
        for (int i = 0; i < carrinho.length; i++) {
            if (i != posCarrinho) {
                listaNova[j] = carrinho[i];
                j++;
            }
        }
        carrinho = listaNova;
        System.out.println("Produto removido do carrinho e devolvido ao estoque do mercado!");
    }

    private void adicionarAoCarrinho(Produtos item) {
        Produtos listaNova[] = new Produtos[carrinho.length + 1];
        for (int i = 0; i < carrinho.length; i++) {
            listaNova[i] = carrinho[i];
        }
        listaNova[carrinho.length] = item;
        carrinho = listaNova;
    }

    private int buscarNoCarrinho(int codigo) {
        for (int i = 0; i < carrinho.length; i++) {
            if (carrinho[i].codigo == codigo) return i;
        }
        return -1;
    }

    private double cantidadADouble(int cant) {
        return (double) cant;
    }
}
package mercadinho.mercadinho;

import java.util.Scanner;

public class Produtos {

    public int codigo;
    public String nome;
    public double preco;
    public int estoque; // En el catálogo es el stock del mercado. En el carrito será la cantidad que compró.

    public void lerCodigo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o codigo: ");
        codigo = sc.nextInt();
    }

    public void lerDados() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        nome = sc.nextLine();

        System.out.print("Digite o preco (use virgula, ex: 3,50): ");
        preco = sc.nextDouble();

        System.out.print("Digite o estoque/quantidade inicial: ");
        estoque = sc.nextInt();
    }

    public void imprime() {
        System.out.println("\n====== PRODUTO ======");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.printf("Preço: R$ %.2f\n", preco);
        System.out.println("Quantidade/Estoque: " + estoque);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mercadinho.mercadinho;
import java.util.Scanner;
public class Mercadinho {
    public static Pessoa[]listaPessoas;
    static ListaPessoas lista= new ListaPessoas();
    static Pessoa p = new Pessoa();
    static ListaProdutos produto=new ListaProdutos();
    static ControleEstoque estoque=new ControleEstoque();
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
        menuOpcoes();
        
    }
    public static void inicio(){
      
      int op;
     
        System.out.println("=========================");
        System.out.println(" Bem-Vindo ao mercadinho");
        System.out.println("=========================");
         
          
        
        System.out.println("VOCE TEM CADASTRO?");
        System.out.println("[1] Nao");
        System.out.println("[2] Sim");
      op=Integer.parseInt(sc.nextLine());
      if(op>2){
            System.out.println("opcao invalida");
            inicio();
                }
        

       
        if(op==1){
            System.out.println("vou te cadastrar");
          lista.Cadastrar();
            System.out.println("cadastrado com sucesso");
            inicio();
      }
    
        if(op==2){
            
            System.out.println("Digite seu CPF:");
            String cpf = sc.nextLine();
            int idx = lista.buscarCPF(cpf);
            if(idx == -1) {
                System.out.println("CPF nao cadastrado");
                inicio();
            }
            
            else {
                 p = lista.lista[idx];
                System.out.println("Ola "+p.nome+" bem vindo ao mecadinho");
                menuOpcoes();
            }
           }
        }
    
        public static void menuOpcoes(){
            int op;
                System.out.println("digite uma opcao");
                System.out.println("[1] comprar");
                System.out.println("[2] alterar dados");
                System.out.println("[3] excluir usuario");
                op=Integer.parseInt(sc.nextLine());
                if(op>3){
                    System.out.println("opcao invalida");
                }
    
        if(op==1){
          estoque.mostraMenu();  
        }
        if(op==2){
          System.out.print("confirme o seu cpf: ");
          String Cpfantigo=sc.nextLine();
          
          System.out.print("digite o seu novo nome: ");
          String novoNome=sc.nextLine();
          
          System.out.print("digite a sua nova idade: ");
          int novaIdade= Integer.parseInt(sc.nextLine());
          
          System.out.print("digite o seu novo cpf: ");
          String novocpf= sc.nextLine();
          
          lista.alterar(Cpfantigo, novocpf, novoNome, novaIdade);
          inicio();
        }
        if(op==3){
          System.out.print("confirme o seu cpf:");
          String cpf=sc.nextLine();
          lista.excluir(cpf);  
          inicio();
        }
        
        }
            

}

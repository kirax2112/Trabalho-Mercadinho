/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mercadinho.mercadinho;
import java.util.Scanner;

public class ListaPessoas {

    public Pessoa lista[];
    
    public ListaPessoas() {
        lista = CsvUtil.ler("pessoas.csv", Pessoa.class);
    }

   public void Cadastrar() { 
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite nome: ");
    String nome = sc.nextLine();
    System.out.print("Digite idade: ");
    int idade = Integer.parseInt(sc.nextLine());
    System.out.print("Digite seu cpf: ");
    String cpf = sc.nextLine();

    Pessoa p = new Pessoa(nome, idade, cpf);

    Pessoa listaNova[] = new Pessoa[lista.length + 1];
    for (int i = 0; i < lista.length; i++) {
        listaNova[i] = lista[i];
    }
    
    listaNova[lista.length] = p;
    
    lista = listaNova;

    CsvUtil.salvar(lista, "pessoas.csv");
}

   
    public int buscarCPF(String cpf) {
        
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].cpf.equals(cpf)) {
                return i;
            }
        }
        return -1;
    }
    public boolean alterar(String cpfAntigo,
            String novoCpf, String novoNome, int novaIdade) {
        
    int posItem = buscarCPF(cpfAntigo);

    if (posItem == -1) {
        System.out.println("CPF não encontrado no sistema.");
        return false; 
    } else {
        
        lista[posItem].cpf = novoCpf;
        lista[posItem].nome = novoNome;
        lista[posItem].idade = novaIdade;
        CsvUtil.salvar(lista, "pessoas.csv");
        System.out.println("dados atualizados");
         
        return true; 
    }
}

    public boolean excluir(String cpf) {
        int posItem = buscarCPF(cpf);
        if (posItem == -1) {
            System.out.println("Cpf não encontrado: " + cpf);
            return false;
        } else {
            Pessoa listaNova[] = new Pessoa[lista.length - 1];
            int pos = 0;
            for (int i = 0; i < lista.length; i++) {
                if (i != posItem) {
                    listaNova[pos] = lista[i];
                    pos++;
                }
            }
            CsvUtil.salvar(listaNova, "pessoas.csv");
            lista = listaNova;
             System.out.println("excluido com sucesso");
            return true;
           
        }
    }

    

}
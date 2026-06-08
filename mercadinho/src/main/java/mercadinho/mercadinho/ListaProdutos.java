package mercadinho.mercadinho;

public class ListaProdutos {

    private Produtos lista[];

    // CONSTRUTOR
    public ListaProdutos() {
        lista = CsvUtil.ler("produtos.csv", Produtos.class);
        if (lista == null) {
            lista = new Produtos[0];
        }
    }

  
    public Produtos[] getLista() {
        return this.lista;
    }
    
   
    public int getTamanho() {
        return this.lista.length;
    }

  
    public void listar() {
        if (lista.length == 0) {
            System.out.println("O estoque esta vazio.");
        } else {
            System.out.println("=============================================");
            System.out.println(" COD | PRODUTO        | VALOR     | ESTOQUE");
            System.out.println("=============================================");
            for (Produtos p : lista) {
                System.out.printf(" %-3d | %-14s | R$ %-6.2f | %d uni\n", 
                                  p.codigo, p.nome, p.preco, p.estoque);
            }
            System.out.println("============================================");
        }
    }
    public int buscar(int codigo) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].codigo == codigo) {
                return i;
            }
        }
        return -1;
    }

  
    public void adicionar(Produtos item) {
        Produtos listaNova[] = new Produtos[lista.length + 1];
        for (int i = 0; i < lista.length; i++) {
            listaNova[i] = lista[i];
        }
        listaNova[lista.length] = item;
        lista = listaNova;
        
     
        CsvUtil.salvar(lista, "produtos.csv");
    }
    
   
    public void salvarAlteraciones() {
        CsvUtil.salvar(lista, "produtos.csv");
    }
}
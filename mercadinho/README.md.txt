# 🛒 Sistema Mercadinho - Controle de Estoque e Compras

Este é um sistema de gestão de mercado e controle de estoque desenvolvido em **Java**, focado na prática de estruturas de dados (vetores dinâmicos), programação orientada a objetos (POO) e persistência de dados local utilizando arquivos CSV.

O projeto simula tanto o lado do administrador (gerenciamento de catálogo) quanto o lado del cliente (carrinho de compras com atualização de estoque em tempo real).

---

## 🛠️ Funcionalidades do Sistema

### 📦 Gestão de Catálogo (CRUD)
* **Cadastrar Produtos:** Permite adicionar novos produtos ao estoque geral com validação de código único.
* **Buscar Produtos:** Localiza qualquer item rapidamente no sistema utilizando busca por código.
* **Persistência em CSV:** Toda criação ou alteração de produtos é salva automaticamente em um arquivo `produtos.csv` (o banco de dados do sistema).

### 🛒 Fluxo de Compra e Carrinho
* **Catálogo Dinâmico:** O menu principal exibe o catálogo formatado em colunas alinhadas com o estoque atual.
* **Adicionar ao Carrinho:** O cliente escolhe a quantidade desejada. O sistema valida se há estoque suficiente e abate a quantidade do mercado geral imediatamente.
* **Alterar Quantidade:** É possível modificar a quantidade de um item já comprado diretamente no carrinho (o sistema calcula e devolve ou retira o estoque do mercado de forma automática).
* **Remover do Carrinho:** Remove o item selecionado do carrinho e devolve todas as unidades intactas ao estoque do mercado.
* **Cálculo de Totais:** Exibe o valor total de cada item comprado e o **Total Acumulado do Carrinho** em tempo real.

---

## 🏗️ Arquitetura e Estrutura de Classes

Para manter o código limpo, seguro e evitar erros de loop de compilação, o sistema foi estruturado seguindo boas práticas de encapsulamento:

* **`Produtos.java`:** Classe molde que define os atributos de um produto (código, nome, preço, estoque) e os métodos de leitura do teclado.
* **`ListaProdutos.java`:** Responsável exclusiva por carregar, listar e gerenciar o vetor principal do catálogo conectado ao arquivo CSV. Utiliza métodos privados e um método público `getLista()` (Getter seguro) para compartilhar os dados sem expor a estrutura interna.
* **`ControleEstoque.java`:** O "cérebro" do sistema. Gerencia o menu de interação, o vetor do carrinho de compras e faz a ponte lógica de negócios entre o cliente e o catálogo de produtos.
* **`CsvUtil.java`:** Classe utilitária responsável pela leitura e escrita física dos dados no disco rígido.

---

## 🖥️ Demonstração da Interface de Console

O sistema utiliza formatação avançada via `System.out.printf` para garantir que os dados fiquem perfeitamente alinhados em colunas, imitando uma tabela real:

```text
===== [CATÁLOGO] PRODUTOS DISPONÍVEIS NO MERCADO =====
--------------------------------------------------
 COD | PRODUTO        | VALOR     | ESTOQUE
--------------------------------------------------
 1   | Coca cola      | R$ 3.50   | 10 uni
 12  | Feijao         | R$ 11.00  | 5 uni
--------------------------------------------------

================ OPÇÕES DE GESTÃO =================
[1] Comprar um produto (Adicionar ao seu Carrinho)
[2] Ver seus PRODUTOS COMPRADOS (Alterar/Excluir)
[3] Criar/Cadastrar novo produto no catálogo
[4] Buscar produto no estoque
[0] Sair para o menu principal
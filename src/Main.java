import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Inicializando as variáveis
        Scanner scan = new Scanner(System.in);
        boolean executando;
        boolean executando2 = true;
        int opcao;
        //Variáveis do cadastro de cliente e produto
        String nome;
        //Variáveis do cadastro de cliente
        String telefone;
        String email;
        String endereco;
        SistemaCadastro<Cliente> cadastroClientes = new SistemaCadastro<>();
        //Variáveis do cadastro de produto
        String preco;
        int qtd;
        SistemaCadastro<Produto> cadastroProdutos = new SistemaCadastro<>();


        while (executando2) {
            System.out.println("+-+-+-+-+-+-SEJA BEM VINDO AO SISTEMA DO _Coffee Shops Tia Rosa_!-+-+-+-+-+-+\n\n");
            System.out.println("Insira qual subsitema deseja acessar:\n");
            System.out.println("1 - Cadastro de Clientes\n");
            System.out.println("2 - Controle de estoque de produtos\n");
            System.out.println("3 - Detalhamento cardápio\n");
            System.out.println("4 - Sair\n");
            executando = true;
            try {
                opcao = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número.");
                continue;
            }
            switch (opcao) {
                case 1:

                    while (executando) {
                        System.out.println("----Cadastro de Clientes v1.0----");
                        System.out.println("1 - Adicionar Cliente");
                        System.out.println("2 - Buscar Cliente");
                        System.out.println("3 - Ver lista de Clientes");
                        System.out.println("4 - Sair para Menu principal");

                        //Tratativa de erro para obrigar a inserir um argumento contendo apenas números.
                        try {
                            opcao = Integer.parseInt(scan.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Entrada inválida. Digite um número.");
                            continue;
                        }

                        //Uso de switch case para seleção da opção
                        switch (opcao) {
                            case 1:

                                System.out.println("Digite o nome do Cliente: ");
                                nome = scan.nextLine();

                                System.out.println("Digite o telefone do Cliente: ");
                                telefone = scan.nextLine();
                                // Tratativa de erro. Somente aceita se for composto por dígitos e tiver tamanho 11 (opcional)
                                while (!telefone.matches("\\d{11}")) {
                                    System.out.println("Telefone inválido. Digite exatamente 11 números!");
                                    telefone = scan.nextLine();
                                }

                                System.out.println("Digite o email do Cliente: ");
                                email = scan.nextLine();
                                //Tratativa de erro. Obrigar a inserir um formato de e-mail válido ( que contém @ pelo menos ).
                                while (!email.contains("@")) {
                                    System.out.println("E-mail inválido. Digite novamente!");
                                    email = scan.nextLine();
                                }

                                System.out.println("Insira o endereço separado por vírgulas, do Cliente:");
                                endereco = scan.nextLine();
                                //Tratativa básica para obrigar a inserir endereço separado por vírgulas.
                                while (!endereco.contains(",")) {
                                    System.out.println("Insira novamente, separando as informações por vírgulas!");
                                    endereco = scan.nextLine();
                                }

                                Cliente novoCliente = new Cliente(nome, email, telefone, endereco);
                                cadastroClientes.adicionar(novoCliente);

                                break;

                            case 2:

                                System.out.println("Digite o nome do cliente para buscar: ");
                                String nomeBusca = scan.nextLine();
                                Generica clienteEncontrado = cadastroClientes.buscarPorNome(nomeBusca);

                                System.out.println("Resultado da busca: \n");
                                if (clienteEncontrado == null) {
                                    System.out.println("Cliente não encontrado: " + nomeBusca + "\n");
                                    System.out.println("Faça uma nova busca!");
                                } else {
                                    System.out.println("Cliente encontrado:\n" + clienteEncontrado.getFullDetalhes() + "\n");
                                }

                                break;

                            case 3:
                                cadastroClientes.listarTodos();
                                break;

                            case 4:
                                executando = false;
                                break;

                            default:
                                System.out.println("invalido!");
                        }

                    }

                    break;

                case 2:

                    while (executando) {
                        System.out.println("----Cadastro de Produtos v1.0----");
                        System.out.println("1 - Adicionar Produto");
                        System.out.println("2 - Buscar Produto");
                        System.out.println("3 - Avaliar estoque de produtos");
                        System.out.println("4 - Sair para Menu Principal");

                        //Tratativa de erro para obrigar a inserir um argumento contendo apenas números.
                        try {
                            opcao = Integer.parseInt(scan.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Entrada inválida. Digite um número.");
                            continue;
                        }

                        if (opcao == 1) {

                            System.out.println("Digite o nome do Produto: ");
                            nome = scan.nextLine();
                            System.out.println("Digite o preço do produto: ");
                            preco = scan.nextLine();
                            System.out.println("Digite a quantidade do produto: ");
                            qtd = scan.nextInt();

                            Produto novoProduto = new Produto(nome, preco, qtd);
                            cadastroProdutos.adicionar(novoProduto);

                        } else if (opcao == 2) {

                            System.out.println("Digite o nome do Produto para buscar: ");
                            String nomeBusca = scan.nextLine();
                            Generica produtoEncontrado = cadastroProdutos.buscarPorNome(nomeBusca);

                            System.out.println("Resultado da busca: \n");
                            if (cadastroProdutos.buscarPorNome(nomeBusca) == null) {
                                System.out.println("Produto não encontrado: " + nomeBusca + "\n");
                                System.out.println("Faça uma nova busca!");
                            } else {
                                System.out.println("Produto encontrado:\n" + produtoEncontrado.getFullDetalhes() + "\n");
                            }
                        } else if (opcao == 3) {
                            cadastroProdutos.listarTodos();
                        } else if (opcao == 4) {
                            executando = false;
                        } else {
                            System.out.println("Opção inválida.");
                        }
                    }
                    break;
                case 3:

                    System.out.println("----Cardápio Coffe Shops v1.0----");
                    System.out.println("Escolha dentre os itens abaixo:\n");
                    System.out.println("1 - Café Expresso R$ 2,99");
                    System.out.println("2 - Café com leite R$ 3,99");
                    System.out.println("3 - Chá R$ 1,99");

                    boolean executando3 = true;
                    try {
                        opcao = Integer.parseInt(scan.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Digite um número.");
                        continue;
                    }

                    if (opcao == 1) {

                        cadastroProdutos.buscarCardapio("Café", 1);

                    }

                    break;

                case 4:

                    executando2 = false;

                    break;

                default:

                    break;
            }
        }
    }
}
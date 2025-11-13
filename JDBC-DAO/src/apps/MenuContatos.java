package apps;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import dao.Contatos2Dao;
import model.Contatos2;

public class MenuContatos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 6) {

            System.out.println("\n=== MENU CONTATOS ===");
            System.out.println("1 - Inserir contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Buscar por letra");
            System.out.println("4 - Pesquisar por ID");
            System.out.println("5 - Alterar contato por ID");
            System.out.println("6 - Remover contato por ID");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1:
                    inserir(sc);
                    break;

                case 2:
                    listar();
                    break;

                case 3:
                    buscarPorLetra(sc);
                    break;

                case 4:
                    pesquisarPorId(sc);
                    break;

                case 5:
                    alterar(sc);
                    break;

                case 6:
                    remover(sc);
                    break;

                case 7:
                    System.out.println("Você saiu do sistema!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }

    // inserir contato
    
    public static void inserir(Scanner sc) {
        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Endereço: ");
            String endereco = sc.nextLine();

            Contatos2 c = new Contatos2();
            c.setNome(nome);
            c.setEmail(email);
            c.setEndereco(endereco);

            Contatos2Dao dao = new Contatos2Dao();
            dao.adicionaContato2(c);

            System.out.println("Contato inserido com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // listar todos os contatos
    
    public static void listar() {
        try {
            Contatos2Dao dao = new Contatos2Dao();
            List<Contatos2> lista = dao.getLista();

            System.out.println("=== LISTA DE CONTATOS ===");
            for (Contatos2 c : lista) {
                System.out.println(c.getNome() + " | " + c.getEmail() + " | " + c.getEndereco());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // buscar contato por letra
    
    public static void buscarPorLetra(Scanner sc) {
        try {
            System.out.print("Digite a letra: ");
            String letra = sc.nextLine();

            Contatos2Dao dao = new Contatos2Dao();
            List<Contatos2> lista = dao.buscarPorLetra(letra);

            System.out.println("=== RESULTADOS ===");
            for (Contatos2 c : lista) {
                System.out.println(c.getNome() + " | " + c.getEmail());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // pesquisar contato por ID
    
    public static void pesquisarPorId(Scanner sc) {
        try {
            System.out.print("Digite o ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Contatos2Dao dao = new Contatos2Dao();
            Contatos2 c = dao.pesquisar(id);

            if (c != null) {
                System.out.println("=== CONTATO ENCONTRADO ===");
                System.out.println("Nome: " + c.getNome());
                System.out.println("Email: " + c.getEmail());
                System.out.println("Endereço: " + c.getEndereco());
            } else {
                System.out.println("Nenhum contato encontrado com esse ID.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // alterar contato
    
    public static void alterar(Scanner sc) {
        try {
            System.out.print("ID do contato a alterar: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Novo nome: ");
            String nome = sc.nextLine();

            System.out.print("Novo email: ");
            String email = sc.nextLine();

            System.out.print("Novo endereço: ");
            String endereco = sc.nextLine();

            Contatos2 c = new Contatos2();
            c.setNome(nome);
            c.setEmail(email);
            c.setEndereco(endereco);

            Contatos2Dao dao = new Contatos2Dao();
            dao.alterar(c, id);

            System.out.println("Contato atualizado!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // remover contato
    
    public static void remover(Scanner sc) {
        try {
            System.out.print("ID para remover: ");
            int id = Integer.parseInt(sc.nextLine());

            Contatos2Dao dao = new Contatos2Dao();
            dao.remove(id);

            System.out.println("Contato removido!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

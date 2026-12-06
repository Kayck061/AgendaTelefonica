package agenda;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;

/** Classe principal: menu interativo da Agenda Telefônica. */
public class AgendaTeste {

    public static void main(String[] args) {
        AgendaTelefonica agenda = new AgendaTelefonica();
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            exibirMenu();
            try {
                opcao = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            try {
                switch (opcao) {
                    case 1 -> {
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Telefone: ");
                        String tel = sc.nextLine();
                        System.out.print("E-mail: ");
                        String email = sc.nextLine();
                        agenda.adicionarContato(new Contato(nome, tel, email));
                        System.out.println("✔ Contato adicionado com sucesso!");
                    }
                    case 2 -> {
                        System.out.print("Nome do contato a remover: ");
                        agenda.removerContato(sc.nextLine());
                        System.out.println("✔ Contato removido com sucesso!");
                    }
                    case 3 -> {
                        System.out.print("Nome do contato a buscar: ");
                        System.out.println(agenda.buscarContato(sc.nextLine()));
                    }
                    case 4 -> {
                        List<Contato> contatos = agenda.listarContatos();
                        if (contatos.isEmpty()) System.out.println("A agenda está vazia.");
                        else contatos.forEach(System.out::println);
                    }
                    case 5 -> System.out.println("Encerrando... Até logo!");
                    case 6 -> {
                        System.out.print("Nome do contato a atualizar: ");
                        String nome = sc.nextLine();
                        agenda.buscarContato(nome); // garante que existe
                        System.out.print("Novo telefone: ");
                        String tel = sc.nextLine();
                        System.out.print("Novo e-mail: ");
                        String email = sc.nextLine();
                        agenda.atualizarContato(nome, tel, email);
                        System.out.println("✔ Contato atualizado com sucesso!");
                    }
                    default -> System.out.println("✖ Opção inválida. Escolha de 1 a 6.");
                }
            } catch (ContatoNaoEncontradoException e) {
                System.out.println("✖ " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("✖ " + e.getMessage());
            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("✖ Já existe um contato com esse nome.");
            } catch (SQLException e) {
                System.out.println("✖ Erro de banco de dados: " + e.getMessage());
            }
        } while (opcao != 5);

        sc.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== AGENDA TELEFÔNICA =====");
        System.out.println("1 - Adicionar um novo contato");
        System.out.println("2 - Remover um contato existente");
        System.out.println("3 - Buscar um contato pelo nome");
        System.out.println("4 - Listar todos os contatos");
        System.out.println("6 - Atualizar um contato");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção: ");
    }
}

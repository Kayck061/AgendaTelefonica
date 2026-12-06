import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AgendaTeste {

    public static void main(String[] args) {
        AgendaTelefonica agenda = new AgendaTelefonica();
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n===== AGENDA TELEFÔNICA =====");
            System.out.println("1. Adicionar um novo contato");
            System.out.println("2. Remover um contato existente");
            System.out.println("3. Buscar um contato pelo nome");
            System.out.println("4. Listar todos os contatos");
            System.out.println("5. Sair do programa");
            System.out.println("6. Atualizar um contato");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine().trim());

                switch (opcao) {
                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine().trim();
                        System.out.print("Telefone: ");
                        String tel = sc.nextLine().trim();
                        System.out.print("E-mail: ");
                        String email = sc.nextLine().trim();
                        if (nome.isEmpty() || tel.isEmpty()) {
                            System.out.println("Nome e telefone são obrigatórios.");
                            break;
                        }
                        agenda.adicionarContato(new Contato(nome, tel, email));
                        System.out.println("Contato adicionado com sucesso!");
                        break;

                    case 2:
                        System.out.print("Nome do contato a remover: ");
                        agenda.removerContato(sc.nextLine().trim());
                        System.out.println("Contato removido com sucesso!");
                        break;

                    case 3:
                        System.out.print("Nome do contato: ");
                        System.out.println(agenda.buscarContato(sc.nextLine().trim()));
                        break;

                    case 4:
                        List<Contato> contatos = agenda.listarContatos();
                        if (contatos.isEmpty()) {
                            System.out.println("Nenhum contato cadastrado.");
                        } else {
                            contatos.forEach(System.out::println);
                        }
                        break;

                    case 5:
                        System.out.println("Encerrando o programa. Até logo!");
                        break;

                    case 6:
                        System.out.print("Nome do contato a atualizar: ");
                        String atual = sc.nextLine().trim();
                        Contato existente = agenda.buscarContato(atual);
                        System.out.print("Novo nome [" + existente.getNome() + "]: ");
                        String n = sc.nextLine().trim();
                        System.out.print("Novo telefone [" + existente.getTelefone() + "]: ");
                        String t = sc.nextLine().trim();
                        System.out.print("Novo e-mail [" + existente.getEmail() + "]: ");
                        String e = sc.nextLine().trim();
                        agenda.atualizarContato(atual, new Contato(
                                n.isEmpty() ? existente.getNome() : n,
                                t.isEmpty() ? existente.getTelefone() : t,
                                e.isEmpty() ? existente.getEmail() : e));
                        System.out.println("Contato atualizado com sucesso!");
                        break;

                    default:
                        System.out.println("Opção inválida. Escolha de 1 a 6.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Digite apenas números.");
                opcao = 0;
            } catch (ContatoNaoEncontradoException ex) {
                System.out.println(ex.getMessage());
            } catch (SQLException ex) {
                System.out.println("Erro no banco de dados: " + ex.getMessage());
            }
        } while (opcao != 5);

        sc.close();
    }
}

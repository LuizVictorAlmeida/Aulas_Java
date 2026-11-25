package aula8.Desafios;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[][] usuarios = new String[100][4];

        usuarios[0][0] = "ID";
        usuarios[0][1] = "Nome";
        usuarios[0][2] = "E-mail";
        usuarios[0][3] = "Telefone";

        int totalLinhas = 1;
        int opcao;

        do {
            System.out.println("""
                    
                    === SISTEMA DE CADASTRO ===
                    1 - Cadastrar Usuário
                    2 - Consultar Usuários
                    3 - Atualizar Usuário
                    4 - Deletar Usuário
                    0 - Sair
                    """);
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    totalLinhas = cadastrarUsuario(usuarios, totalLinhas, scanner);
                    break;
                case 2:
                    consultarUsuarios(usuarios);
                    break;
                case 3:
                    atualizarUsuario(usuarios, scanner);
                    break;
                case 4:
                    deletarUsuario(usuarios, scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static int cadastrarUsuario(String[][] matriz, int linhaAtual, Scanner scanner) {
        if (linhaAtual >= matriz.length) {
            System.out.println("Limite máximo de cadastros atingido!");
            return linhaAtual;
        }

        System.out.println("\n--- Novo Cadastro ---");
        System.out.print("ID: ");
        matriz[linhaAtual][0] = scanner.nextLine();

        System.out.print("Nome: ");
        matriz[linhaAtual][1] = scanner.nextLine();

        System.out.print("E-mail: ");
        matriz[linhaAtual][2] = scanner.nextLine();

        System.out.print("Telefone: ");
        matriz[linhaAtual][3] = scanner.nextLine();

        System.out.println("Usuário cadastrado com sucesso!");
        return linhaAtual + 1;
    }

    public static void consultarUsuarios(String[][] matriz) {
        System.out.println("\n--------------------------------------------------------------");
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null) {
                System.out.println(
                        matriz[i][0] + "\t| " +
                                matriz[i][1] + "\t| " +
                                matriz[i][2] + "\t| " +
                                matriz[i][3]
                );
                if (i == 0) {
                    System.out.println("--------------------------------------------------------------");
                }
            }
        }
    }

    public static void atualizarUsuario(String[][] matriz, Scanner scanner) {
        System.out.print("\nDigite o ID do usuário que deseja atualizar: ");
        String idBusca = scanner.nextLine();

        int linhaEncontrada = buscarLinhaPorId(matriz, idBusca);

        if (linhaEncontrada != -1) {
            System.out.print("Novo Nome: ");
            matriz[linhaEncontrada][1] = scanner.nextLine();

            System.out.print("Novo E-mail: ");
            matriz[linhaEncontrada][2] = scanner.nextLine();

            System.out.print("Novo Telefone: ");
            matriz[linhaEncontrada][3] = scanner.nextLine();

            System.out.println("Usuário atualizado com sucesso!");
        } else {
            System.out.println("Usuário com ID '" + idBusca + "' não encontrado.");
        }
    }

    public static void deletarUsuario(String[][] matriz, Scanner scanner) {
        System.out.print("\nDigite o ID do usuário que deseja deletar: ");
        String idBusca = scanner.nextLine();

        int linhaEncontrada = buscarLinhaPorId(matriz, idBusca);

        if (linhaEncontrada != -1) {
            for (int j = 0; j < matriz[linhaEncontrada].length; j++) {
                matriz[linhaEncontrada][j] = null;
            }
            System.out.println("Usuário removido com sucesso!");
        } else {
            System.out.println("Usuário com ID '" + idBusca + "' não encontrado.");
        }
    }

    public static int buscarLinhaPorId(String[][] matriz, String id) {
        for (int i = 1; i < matriz.length; i++) {
            if (matriz[i][0] != null && matriz[i][0].equals(id)) {
                return i;
            }
        }
        return -1;
    }
}

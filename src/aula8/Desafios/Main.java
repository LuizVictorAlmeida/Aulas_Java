package aula8.Desafios;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);

        String[][] usuarios = new String[100][4];
        int totalUsuarios = 0;
        int opcao = -1;

        while(opcao !=0){
            System.out.println("""
                    --- Sistema de Cadastro ---
                    
                    1 - Cadastrar
                    2 - Consultar
                    3 - Atualizar
                    4 - Deletar
                    0 - Sair
                    """);
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao){
                case 1:
                    totalUsuarios = cadastrarUsuarios(Usuarios, totalUsuarios, sc);
                    break;
                case 2:
                    consultarUsuarios(usuarios, totalUsuarios);
                    break;
                case 3:
                    atualizarUsuario(usuarios, totalUsuarios, sc);
                    break;
                case 4:
                    ;
            }
        }
    }
}

package aula8.Exemplos;

import java.util.Scanner;

public class Exemplos2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("""
                    Nome:
                """);
        String nome = scanner.nextLine();
        System.out.printf("""
                    \tIdade:
                """);
        int idade = scanner.nextInt();
        imprimeDadosPessoais(idade,nome);
    }
    public static void imprimeDadosPessoais(int idade, String nome){
        System.out.println("Nome: "+nome);
        System.out.println("Idade: "+idade);
    }
}

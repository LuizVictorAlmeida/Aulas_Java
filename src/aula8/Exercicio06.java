package aula8;

import java.util.Scanner;

public class Exercicio06 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        boolean ehPar = verificarPar(numero);
        System.out.println("O número é par? " + ehPar);

        scanner.close();
    }

    public static boolean verificarPar(int numero) {
        return numero % 2 == 0;
    }
}
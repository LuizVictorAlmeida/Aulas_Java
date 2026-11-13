package aula8;

import java.util.Scanner;

public class Exercicio03 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o numero que vc quer dobrar: ");
        int numero = scanner.nextInt();

        System.out.printf("O dobro do numero "+numero+" é: "+dobrar(numero));
    }
    public static int dobrar(int numero){
        return numero*2;
    }
}

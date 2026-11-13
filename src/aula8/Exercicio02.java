package aula8;
import java.util.Scanner;

public class Exercicio02 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        int parametro1 = scanner.nextInt();

        System.out.print("Digite o primeiro numero: ");
        int parametro2 = scanner.nextInt();

        System.out.printf("A soma dos numeros é: "+somar(parametro1,parametro2));
    }

    public static int somar(int parametro1, int parametro2) {
        return parametro1 + parametro2;
    }

}

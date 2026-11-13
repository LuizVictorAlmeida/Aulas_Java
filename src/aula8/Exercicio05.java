package aula8;

import java.util.Scanner;

public class Exercicio05 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double nota3 = sc.nextDouble();

        System.out.print("A media do aluno é: "+calcularMedia(nota1,nota2,nota3));
    }
    public static double calcularMedia(double nota1, double nota2, double nota3){
        return (nota1 + nota2 + nota3) /3;
    }
}

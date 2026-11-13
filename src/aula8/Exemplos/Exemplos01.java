package aula8.Exemplos;

import java.util.Scanner;

public class Exemplos01 {
    static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Digite o lado do quadrado: ");
        int lado = scanner.nextInt();
        calcularAreaQuadrado(lado);

        int areaQuadrado = calcularAreaQuadrado(lado);
        System.out.println("Area do Quadrado = "+areaQuadrado);
    }
    public static int calcularAreaQuadrado(int lado){
        return lado*lado;
    }

}

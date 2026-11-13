package aula8;

import java.util.Scanner;

public class Exercicio04 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a temperatura em celsius: ");
        double celcius = scanner.nextDouble();
        double fahrenheit = converterCelsiusParaFahrenheit(celcius);
        System.out.print("A temperatura "+celcius+"° em celsius é: "+fahrenheit+" em fahrenheit");
    }

    public static double converterCelsiusParaFahrenheit(double celsius){
        return celsius * 1.8 + 32;
    }
}

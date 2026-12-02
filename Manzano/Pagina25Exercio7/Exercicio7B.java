package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        // Atenção: 5.0 / 9.0 evita que a divisão inteira dê zero!
        double celsius = (fahrenheit - 32.0) * (5.0 / 9.0);

        System.out.printf("Temperatura em Celsius: %.2f °C%n", celsius);
        sc.close();
    }
}

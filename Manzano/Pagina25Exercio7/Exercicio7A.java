package Manzano.Pagina25Exercio7;
import java.util.Scanner;

public class Exercicio7A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (9.0 * celsius + 160.0) / 5.0;

        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", fahrenheit);
        sc.close();
    }
}

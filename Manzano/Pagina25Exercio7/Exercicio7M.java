package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7M {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = entradadaDeDados.nextDouble();

        System.out.print("Digite o valor de B: ");
        double b = entradadaDeDados.nextDouble();

        System.out.print("Digite o valor de C: ");
        double c = entradadaDeDados.nextDouble();

        double soma = a + b + c;
        double quadradoDaSoma = soma * soma;

        System.out.printf("O quadrado da soma é: %.2f%n", quadradoDaSoma);

        entradadaDeDados.close();
    }
}

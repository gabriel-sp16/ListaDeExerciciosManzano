package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7L {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = entradaDeDados.nextDouble();

        System.out.print("Digite o valor de B: ");
        double b = entradaDeDados.nextDouble();

        System.out.print("Digite o valor de C: ");
        double c = entradaDeDados.nextDouble();

        double somaQuadrados = (a * a) + (b * b) + (c * c);

        System.out.printf("A soma dos quadrados é: %.2f%n", somaQuadrados);

        entradaDeDados.close();
    }
}

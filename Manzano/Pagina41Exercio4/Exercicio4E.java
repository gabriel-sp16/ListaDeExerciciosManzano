package Manzano.Pagina41Exercio4;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio4E {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = entradaDeDados.nextDouble();
        System.out.print("Digite o valor de B: ");
        double b = entradaDeDados.nextDouble();
        System.out.print("Digite o valor de C: ");
        double c = entradaDeDados.nextDouble();

        if (a == 0) {
            System.out.println("Não é uma equação de segundo grau (A deve ser diferente de zero).");
        } else {
            double delta = (b * b) - (4 * a * c);

            if (delta < 0) {
                System.out.println("Não existem raízes reais (Delta negativo).");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.printf("Existe apenas uma raiz real: x = %.2f%n", x);
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.printf("Existem duas raízes reais: x1 = %.2f e x2 = %.2f%n", x1, x2);
            }
        }

        entradaDeDados.close();
    }
}

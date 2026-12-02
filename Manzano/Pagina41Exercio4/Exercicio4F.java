package Manzano.Pagina41Exercio4;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio4F {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = entradaDeDados.nextDouble();
        System.out.print("Digite o valor de B: ");
        double b = entradaDeDados.nextDouble();
        System.out.print("Digite o valor de C: ");
        double c = entradaDeDados.nextDouble();

        double aux;
        if (a > b) {
            aux = a;
            a = b;
            b = aux;
        }
        if (a > c) {
            aux = a;
            a = c;
            c = aux;
        }
        if (b > c) {
            aux = b;
            b = c;
            c = aux;
        }

        System.out.println("Valores em ordem crescente: " + a + ", " + b + ", " + c);
        entradaDeDados.close();
    }
}
